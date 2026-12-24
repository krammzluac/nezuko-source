package com.wardrumstudios.utils;

import android.content.res.Configuration;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewParent;
import b4.e;
import b4.f;
import b4.g;
import b4.i;
import b4.j;
import b4.k;
import b4.l;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.nezukosamp.game.BuildConfig;
import j2.m;
import java.io.PrintStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class WarGamepad extends WarBilling implements f {
    private static final int COMMAND_DOWN = 2;
    private static final int COMMAND_FIRE = 16;
    private static final int COMMAND_LEFT = 8;
    private static final int COMMAND_RIGHT = 4;
    private static final int COMMAND_STATUS = 64;
    private static final int COMMAND_STOP = 32;
    private static final int COMMAND_UP = 1;
    static int MAX_GAME_PADS = 4;
    private static final int OSGT_60beat = 2;
    private static final int OSGT_AmazonGamepad = 12;
    private static final int OSGT_AmazonRemote = 11;
    private static final int OSGT_AndroidTV = 13;
    private static final int OSGT_Gamestop = 3;
    private static final int OSGT_Generic = 5;
    private static final int OSGT_IOSExtended = 9;
    private static final int OSGT_IOSSimple = 10;
    private static final int OSGT_Moga = 4;
    private static final int OSGT_MogaPro = 7;
    private static final int OSGT_Nyko = 6;
    private static final int OSGT_PS3 = 8;
    private static final int OSGT_Xbox360 = 0;
    private static final int OSGT_XperiaPlay = 1;
    private static final int OSX360_A = 1;
    private static final int OSX360_AXIS_L2 = 4;
    private static final int OSX360_AXIS_R2 = 5;
    private static final int OSX360_AXIS_X1 = 0;
    private static final int OSX360_AXIS_X2 = 2;
    private static final int OSX360_AXIS_Y1 = 1;
    private static final int OSX360_AXIS_Y2 = 3;
    private static final int OSX360_B = 2;
    private static final int OSX360_BACK = 32;
    private static final int OSX360_DPADDOWN = 512;
    private static final int OSX360_DPADLEFT = 1024;
    private static final int OSX360_DPADRIGHT = 2048;
    private static final int OSX360_DPADUP = 256;
    private static final int OSX360_L1 = 64;
    private static final int OSX360_L3 = 4096;
    private static final int OSX360_R1 = 128;
    private static final int OSX360_R3 = 8192;
    private static final int OSX360_START = 16;
    private static final int OSX360_X = 4;
    private static final int OSX360_Y = 8;
    private static final int OSXP_BACK = 16384;
    private static final int OSXP_GP_MENU = 32768;
    private static final int OSXP_MENU = 4096;
    private static final int OSXP_SEARCH = 8192;
    private static final String TAG = "WarGamepad";
    public GamePad[] GamePads;
    protected boolean IsAndroidTV = false;
    e mogaController = null;

    public class GamePad {
        public boolean GamepadTouchReversed;
        int deviceId;
        private boolean isXperia;
        public long lastConnect;
        public long lastDisconnect;
        private UsbDeviceConnection mGamepadConnection;
        private UsbDevice mGamepadDevice;
        private UsbEndpoint mGamepadEndpointIntr;
        private Thread mGamepadThread;
        private InputDevice mLastGamepadInputDevice;
        public int numGamepadTouchSamples;
        boolean is360 = true;
        public boolean reportPS3as360 = true;
        boolean active = false;
        public int GamepadType = -1;
        public float[] GamepadAxes = new float[WarGamepad.OSGT_Nyko];
        public int[] GamepadTouches = new int[16];
        public int GamepadDpadHack = 0;
        public int GamepadButtonMask = 0;
        boolean mightBeNyko = false;
        int NykoCheckHacks = 0;
        boolean DpadIsAxis = false;
        e mogaController = null;
        float mobiX = 0.0f;
        float mobiY = 0.0f;

        public GamePad() {
        }
    }

    private void ClearBadJoystickAxis(GamePad gamePad) {
        float[] fArr = gamePad.GamepadAxes;
        if (fArr[0] == -1.0f && fArr[1] == -1.0f && fArr[2] == -1.0f && fArr[3] == -1.0f) {
            System.out.println("Clearing Bad Joystick Axis");
            float[] fArr2 = gamePad.GamepadAxes;
            fArr2[0] = 0.0f;
            fArr2[1] = 0.0f;
            fArr2[2] = 0.0f;
            fArr2[3] = 0.0f;
            gamePad.GamepadType = -1;
        }
    }

    private static boolean IsValidAxis(MotionEvent motionEvent, InputDevice inputDevice, int i9) {
        return inputDevice.getMotionRange(i9, motionEvent.getSource()) != null;
    }

    private static float getCenteredAxis(MotionEvent motionEvent, InputDevice inputDevice, int i9, int i10) {
        InputDevice.MotionRange motionRange = inputDevice.getMotionRange(i9, motionEvent.getSource());
        if (motionRange == null) {
            return 0.0f;
        }
        float flat = motionRange.getFlat();
        float axisValue = i10 < 0 ? motionEvent.getAxisValue(i9) : motionEvent.getHistoricalAxisValue(i9, i10);
        if (Math.abs(axisValue) > flat) {
            return axisValue;
        }
        return 0.0f;
    }

    private void processJoystickInput(MotionEvent motionEvent, int i9) {
        float f9;
        int iGetDeviceIndex = GetDeviceIndex(motionEvent.getDeviceId(), motionEvent.getSource());
        if (iGetDeviceIndex == -1) {
            iGetDeviceIndex = GetFreeIndex(motionEvent.getDeviceId(), motionEvent.getDevice() != null ? motionEvent.getDevice().getSources() : 0);
            if (iGetDeviceIndex == -1) {
                if ((motionEvent.getSource() & 16) != 0) {
                    System.out.println("********************ERROR********* cannot assign controller");
                    return;
                }
                return;
            }
        }
        GamePad gamePad = this.GamePads[iGetDeviceIndex];
        gamePad.GamepadAxes[0] = getCenteredAxis(motionEvent, gamePad.mLastGamepadInputDevice, 0, i9);
        gamePad.GamepadAxes[1] = getCenteredAxis(motionEvent, gamePad.mLastGamepadInputDevice, 1, i9);
        gamePad.GamepadAxes[2] = getCenteredAxis(motionEvent, gamePad.mLastGamepadInputDevice, OSGT_AmazonRemote, i9);
        gamePad.GamepadAxes[3] = getCenteredAxis(motionEvent, gamePad.mLastGamepadInputDevice, 14, i9);
        if (IsValidAxis(motionEvent, gamePad.mLastGamepadInputDevice, 17) || IsValidAxis(motionEvent, gamePad.mLastGamepadInputDevice, 23)) {
            float centeredAxis = getCenteredAxis(motionEvent, gamePad.mLastGamepadInputDevice, 17, i9);
            if (centeredAxis == 0.0f) {
                float[] fArr = gamePad.GamepadAxes;
                float centeredAxis2 = getCenteredAxis(motionEvent, gamePad.mLastGamepadInputDevice, 23, i9);
                fArr[4] = centeredAxis2;
                centeredAxis = centeredAxis2;
            }
            gamePad.GamepadAxes[4] = centeredAxis;
        }
        if (IsValidAxis(motionEvent, gamePad.mLastGamepadInputDevice, 18) || IsValidAxis(motionEvent, gamePad.mLastGamepadInputDevice, 22)) {
            float centeredAxis3 = getCenteredAxis(motionEvent, gamePad.mLastGamepadInputDevice, 18, i9);
            if (centeredAxis3 == 0.0f) {
                float[] fArr2 = gamePad.GamepadAxes;
                float centeredAxis4 = getCenteredAxis(motionEvent, gamePad.mLastGamepadInputDevice, 22, i9);
                fArr2[5] = centeredAxis4;
                centeredAxis3 = centeredAxis4;
            }
            gamePad.GamepadAxes[5] = centeredAxis3;
        }
        if (gamePad.GamepadType == OSGT_Nyko || SystemClock.uptimeMillis() - gamePad.lastConnect <= 1000) {
            return;
        }
        float centeredAxis5 = getCenteredAxis(motionEvent, gamePad.mLastGamepadInputDevice, 15, i9);
        float centeredAxis6 = getCenteredAxis(motionEvent, gamePad.mLastGamepadInputDevice, 16, i9);
        if (gamePad.mightBeNyko) {
            float[] fArr3 = gamePad.GamepadAxes;
            float f10 = fArr3[0];
            if (f10 > 0.75f && centeredAxis5 > 0.75f) {
                gamePad.NykoCheckHacks |= 1;
            }
            if (f10 < -0.75f && centeredAxis5 < -0.75f) {
                gamePad.NykoCheckHacks = 2 | gamePad.NykoCheckHacks;
            }
            float f11 = fArr3[1];
            if (f11 > 0.75f && centeredAxis6 > 0.75f) {
                gamePad.NykoCheckHacks = 4 | gamePad.NykoCheckHacks;
            }
            if (f11 < -0.7f && centeredAxis6 < 0.75f) {
                gamePad.NykoCheckHacks |= 8;
            }
            if (f10 > 0.75f) {
                f9 = 0.0f;
                if (centeredAxis5 == 0.0f) {
                    gamePad.mightBeNyko = false;
                }
            } else {
                f9 = 0.0f;
            }
            if (f10 < -0.75f && centeredAxis5 == f9) {
                gamePad.mightBeNyko = false;
            }
            if (f11 > 0.75f && centeredAxis6 == f9) {
                gamePad.mightBeNyko = false;
            }
            if (f11 < -0.75f && centeredAxis6 == f9) {
                gamePad.mightBeNyko = false;
            }
            if (gamePad.NykoCheckHacks == 15) {
                gamePad.GamepadType = OSGT_Nyko;
                System.out.println("detecting NYKO controller");
            }
        }
        if (gamePad.GamepadDpadHack == 1) {
            if (centeredAxis5 <= 0.5f && centeredAxis5 >= -0.5f && centeredAxis6 <= 0.5f && centeredAxis6 >= -0.5f) {
                return;
            } else {
                gamePad.GamepadDpadHack = 0;
            }
        }
        gamePad.GamepadButtonMask = centeredAxis5 > 0.5f ? gamePad.GamepadButtonMask | OSX360_DPADRIGHT : gamePad.GamepadButtonMask & (-2049);
        gamePad.GamepadButtonMask = centeredAxis5 < -0.5f ? gamePad.GamepadButtonMask | OSX360_DPADLEFT : gamePad.GamepadButtonMask & (-1025);
        gamePad.GamepadButtonMask = centeredAxis6 > 0.5f ? gamePad.GamepadButtonMask | OSX360_DPADDOWN : gamePad.GamepadButtonMask & (-513);
        gamePad.GamepadButtonMask = centeredAxis6 < -0.5f ? gamePad.GamepadButtonMask | OSX360_DPADUP : gamePad.GamepadButtonMask & (-257);
    }

    private void sendCommand(int i9, int i10) {
        if (i10 != 64) {
            Log.i(TAG, "sendMove " + i10);
        }
        if (this.GamePads[i9].mGamepadConnection != null) {
            this.GamePads[i9].mGamepadConnection.controlTransfer(33, OSGT_IOSExtended, OSX360_DPADDOWN, 0, new byte[]{(byte) i10}, 1, 0);
        }
    }

    private void setProcessTouchpadAsPointer(boolean z) {
        ViewParent parent;
        PrintStream printStream;
        String str;
        try {
            View rootView = getWindow().getDecorView().getRootView();
            if (rootView == null || (parent = rootView.getParent()) == null) {
                return;
            }
            if (processTouchpadAsPointer(parent, z)) {
                printStream = System.out;
                str = "Processing touchpad as pointer succeeded";
            } else {
                printStream = System.out;
                str = "Processing touchpad as pointer failed";
            }
            printStream.println(str);
        } catch (Exception e9) {
            System.out.println("Unable to set processTouchpadAsPointer: " + e9.toString());
        } catch (NoClassDefFoundError unused) {
        }
    }

    public void CheckNavigation(Configuration configuration) {
        int i9 = configuration.navigationHidden;
        if (i9 == 1 && this.GamePads[0].GamepadType == -1) {
            Log.i(TAG, "Attached xPeria play gamepad.");
            GamePad gamePad = this.GamePads[0];
            gamePad.GamepadType = 1;
            gamePad.is360 = true;
            gamePad.GamepadButtonMask = 0;
            gamePad.lastConnect = SystemClock.uptimeMillis();
            return;
        }
        if (i9 != 2 || this.GamePads[0].GamepadType == -1) {
            return;
        }
        Log.i(TAG, "Detaching xPeria play gamepad.");
        GamePad gamePad2 = this.GamePads[0];
        gamePad2.GamepadType = -1;
        gamePad2.GamepadButtonMask = 0;
        gamePad2.lastDisconnect = SystemClock.uptimeMillis();
    }

    @Override // com.nvidia.devtech.NvEventQueueActivity
    public void GamepadReportSurfaceCreated(SurfaceHolder surfaceHolder) {
        System.out.println("Processing touchpad as pointer...");
        setProcessTouchpadAsPointer(true);
    }

    public int GetDeviceIndex(int i9, int i10) {
        if ((i10 & 16) == 0) {
            return -1;
        }
        for (int i11 = 0; i11 < MAX_GAME_PADS; i11++) {
            GamePad gamePad = this.GamePads[i11];
            if (gamePad.active && gamePad.deviceId == i9) {
                return i11;
            }
        }
        return -1;
    }

    public int GetDeviceIndexByName(String str) {
        return -1;
    }

    public int GetFreeIndex(int i9, int i10) {
        if ((i10 & 16) == 0) {
            return -1;
        }
        for (int i11 = 0; i11 < MAX_GAME_PADS; i11++) {
            GamePad gamePad = this.GamePads[i11];
            if (gamePad.active && gamePad.deviceId == i9) {
                return i11;
            }
        }
        for (int i12 = 0; i12 < MAX_GAME_PADS; i12++) {
            GamePad gamePad2 = this.GamePads[i12];
            if (!gamePad2.active) {
                gamePad2.deviceId = i9;
                gamePad2.active = true;
                return i12;
            }
        }
        return -1;
    }

    public float GetGamepadAxis(int i9, int i10) {
        return this.GamePads[i9].GamepadAxes[i10];
    }

    public int GetGamepadButtons(int i9) {
        return this.GamePads[i9].GamepadButtonMask;
    }

    public int GetGamepadTrack(int i9, int i10, int i11) {
        if (this.GamePads[i9].numGamepadTouchSamples < 4) {
            return 0;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < 4; i13++) {
            i12 += this.GamePads[i9].GamepadTouches[(i13 * 2) + (i10 * 8) + i11];
        }
        return i12 / 4;
    }

    public int GetGamepadType(int i9) {
        return this.GamePads[i9].GamepadType;
    }

    public int GetMogaControllerType(int i9) {
        int iT;
        i iVar = this.mogaController.f2322c;
        if (iVar != null) {
            try {
                iT = ((g) iVar).t();
            } catch (RemoteException unused) {
                iT = 0;
            }
        } else {
            iT = 0;
        }
        if (iT == 0) {
            return 4;
        }
        if (iT == 1) {
            return OSGT_MogaPro;
        }
        System.out.println("Moga controller type = " + iT);
        return OSGT_MogaPro;
    }

    public float GetWithDeadZone(float f9) {
        double d9 = f9;
        if (d9 > 0.25d || d9 < -0.25d) {
            return f9;
        }
        return 0.0f;
    }

    public int InitMogaController(int i9) {
        try {
            this.GamePads[i9].mogaController = new e(this);
            this.GamePads[i9].mogaController.b();
            this.GamePads[i9].mogaController.e(this, new Handler(Looper.getMainLooper()));
            this.GamePads[i9].active = true;
            System.out.println("*****Set Moga as index 0");
            return i9;
        } catch (IllegalArgumentException unused) {
            this.GamePads[i9].mogaController = null;
            return -1;
        }
    }

    @Override // com.wardrumstudios.utils.WarBase
    public void SetGamepad(String str) {
        int iGetDeviceIndexByName = GetDeviceIndexByName(str);
        if (iGetDeviceIndexByName != -1) {
            if (str.equals("GS controller")) {
                this.GamePads[iGetDeviceIndexByName].GamepadType = 3;
            } else if (str.equals("")) {
                this.GamePads[iGetDeviceIndexByName].GamepadType = -1;
            }
        }
    }

    public void SetReportPS3As360(boolean z) {
        for (int i9 = 0; i9 < MAX_GAME_PADS; i9++) {
            this.GamePads[i9].reportPS3as360 = z;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    public void TouchpadEvent(int i9, int i10, int i11, int i12, int i13, int i14) {
        boolean z;
        if (i9 == 0 || i9 == 1) {
            this.GamePads[0].numGamepadTouchSamples = 0;
            if (i9 == 1) {
                UpdateTrack(0, 0, 0, true);
                UpdateTrack(1, 0, 0, true);
                return;
            }
        } else {
            this.GamePads[0].numGamepadTouchSamples++;
        }
        if (i9 != OSGT_Nyko) {
            if (i9 != 2) {
                this.GamePads[0].GamepadTouchReversed = false;
            } else {
                z = false;
            }
            if (this.GamePads[0].GamepadTouchReversed) {
                UpdateTrack(1, i11, i12, z);
                UpdateTrack(0, i13, i14, z);
            } else {
                UpdateTrack(0, i11, i12, z);
                UpdateTrack(1, i13, i14, z);
            }
        }
        this.GamePads[0].GamepadTouchReversed = true;
        z = true;
        if (this.GamePads[0].GamepadTouchReversed) {
            UpdateTrack(1, i11, i12, z);
            UpdateTrack(0, i13, i14, z);
        } else {
            UpdateTrack(0, i11, i12, z);
            UpdateTrack(1, i13, i14, z);
        }
    }

    @Override // com.wardrumstudios.utils.WarBase
    public void USBDeviceAttached(UsbDevice usbDevice, String str) {
        String str2;
        String str3;
        Log.i(TAG, "Device Attached : " + usbDevice);
        if (usbDevice == null) {
            str3 = "Given null device?";
        } else {
            if (usbDevice.getInterfaceCount() == 1) {
                UsbInterface usbInterface = usbDevice.getInterface(0);
                if (usbInterface.getEndpointCount() != 1) {
                    str2 = "could not find endpoint";
                } else {
                    UsbEndpoint endpoint = usbInterface.getEndpoint(0);
                    int i9 = 3;
                    if (endpoint.getType() == 3) {
                        int iGetFreeIndex = GetFreeIndex(usbDevice.getDeviceId(), 16);
                        if (iGetFreeIndex != -1) {
                            this.GamePads[iGetFreeIndex].is360 = true;
                            UsbDeviceConnection usbDeviceConnectionOpenDevice = this.mUsbManager.openDevice(usbDevice);
                            if (usbDeviceConnectionOpenDevice == null || !usbDeviceConnectionOpenDevice.claimInterface(usbInterface, true)) {
                                Log.e(TAG, "Failed to open USB gamepad");
                                GamePad gamePad = this.GamePads[iGetFreeIndex];
                                gamePad.GamepadType = -1;
                                gamePad.mGamepadDevice = null;
                                this.GamePads[iGetFreeIndex].mGamepadConnection = null;
                                this.GamePads[iGetFreeIndex].active = false;
                            } else {
                                Log.i(TAG, "Success, I have a USB gamepad " + usbDevice.toString());
                                this.GamePads[iGetFreeIndex].GamepadType = 0;
                                if (usbDevice.toString().contains("PLAYSTATION")) {
                                    GamePad gamePad2 = this.GamePads[iGetFreeIndex];
                                    gamePad2.is360 = false;
                                    if (!gamePad2.reportPS3as360) {
                                        gamePad2.GamepadType = 8;
                                    }
                                }
                                this.GamePads[iGetFreeIndex].mGamepadDevice = usbDevice;
                                this.GamePads[iGetFreeIndex].mGamepadEndpointIntr = endpoint;
                                this.GamePads[iGetFreeIndex].mGamepadConnection = usbDeviceConnectionOpenDevice;
                                this.GamePads[iGetFreeIndex].mGamepadThread = new Thread(new m(iGetFreeIndex, i9, this));
                                this.GamePads[iGetFreeIndex].mGamepadThread.start();
                                this.GamePads[iGetFreeIndex].lastConnect = SystemClock.uptimeMillis();
                            }
                            super.USBDeviceAttached(usbDevice, str);
                            return;
                        }
                        return;
                    }
                    str2 = "endpoint is not interrupt type";
                }
                Log.e(TAG, str2);
                return;
            }
            str3 = "could not find interface";
        }
        Log.e(TAG, str3);
    }

    @Override // com.wardrumstudios.utils.WarBase
    public void USBDeviceDetached(UsbDevice usbDevice, String str) {
        int iGetDeviceIndex = GetDeviceIndex(usbDevice.getDeviceId(), 16);
        if (iGetDeviceIndex == -1) {
            Log.e(TAG, "Disconnected gamepad, device not connected");
            return;
        }
        if (this.GamePads[iGetDeviceIndex].GamepadType != -1) {
            Log.e(TAG, "Disconnected gamepad, stopping usb thread");
            GamePad gamePad = this.GamePads[iGetDeviceIndex];
            gamePad.GamepadType = -1;
            gamePad.mGamepadDevice = null;
            GamePad gamePad2 = this.GamePads[iGetDeviceIndex];
            gamePad2.GamepadButtonMask = 0;
            if (gamePad2.mGamepadThread != null && !this.GamePads[iGetDeviceIndex].mGamepadThread.isInterrupted()) {
                this.GamePads[iGetDeviceIndex].mGamepadThread.interrupt();
            }
            this.GamePads[iGetDeviceIndex].lastDisconnect = SystemClock.uptimeMillis();
        }
        this.GamePads[iGetDeviceIndex].active = false;
        super.USBDeviceDetached(usbDevice, str);
    }

    /* JADX INFO: renamed from: USBDeviceRun, reason: merged with bridge method [inline-methods] */
    public void lambda$USBDeviceAttached$0(int i9) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1);
        UsbRequest usbRequest = new UsbRequest();
        usbRequest.initialize(this.GamePads[i9].mGamepadConnection, this.GamePads[i9].mGamepadEndpointIntr);
        byte b9 = -1;
        while (true) {
            usbRequest.queue(byteBufferAllocate, 1);
            sendCommand(i9, 64);
            if (this.GamePads[i9].mGamepadConnection.requestWait() != usbRequest) {
                Log.e(TAG, "requestWait failed, exiting");
                return;
            }
            byte b10 = byteBufferAllocate.get(0);
            Log.i(TAG, "****got status " + ((int) b10));
            if (b10 != b9) {
                Log.i(TAG, "got status " + ((int) b10));
                if ((b10 & 16) != 0) {
                    sendCommand(i9, 32);
                }
                b9 = b10;
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
            }
        }
    }

    public void UpdateTrack(int i9, int i10, int i11, boolean z) {
        if (!z) {
            GamePad gamePad = this.GamePads[0];
            int i12 = ((gamePad.numGamepadTouchSamples % 4) * 2) + (i9 * 8);
            int[] iArr = gamePad.GamepadTouches;
            iArr[i12] = i10;
            iArr[i12 + 1] = i11;
            return;
        }
        for (int i13 = 0; i13 < 4; i13++) {
            int i14 = (i13 * 2) + (i9 * 8);
            int[] iArr2 = this.GamePads[0].GamepadTouches;
            iArr2[i14] = i10;
            iArr2[i14 + 1] = i11;
        }
    }

    @Override // d.p, androidx.activity.m, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (this.GamePads[0].isXperia) {
            CheckNavigation(configuration);
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, androidx.fragment.app.u, androidx.activity.m, h2.m, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            e eVar = new e(this);
            this.mogaController = eVar;
            eVar.b();
            this.mogaController.e(this, new Handler(Looper.getMainLooper()));
        } catch (IllegalArgumentException unused) {
            this.mogaController = null;
        }
        this.GamePads = new GamePad[MAX_GAME_PADS];
        for (int i9 = 0; i9 < MAX_GAME_PADS; i9++) {
            this.GamePads[i9] = new GamePad();
        }
        String str = Build.PRODUCT;
        if (str.contains("R800")) {
            Log.i(TAG, "Xperia Play detected.");
            this.GamePads[0].isXperia = true;
            CheckNavigation(getResources().getConfiguration());
        } else {
            Log.i(TAG, "Product ".concat(str));
            Log.i(TAG, "Device " + Build.DEVICE);
        }
    }

    @Override // com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, d.p, androidx.fragment.app.u, android.app.Activity
    public void onDestroy() {
        e eVar = this.mogaController;
        if (eVar != null) {
            eVar.a();
        }
        for (int i9 = 0; i9 < MAX_GAME_PADS; i9++) {
            e eVar2 = this.GamePads[i9].mogaController;
            if (eVar2 != null) {
                eVar2.a();
            }
        }
        super.onDestroy();
    }

    @Override // com.nvidia.devtech.NvEventQueueActivity, android.app.Activity
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int iGetDeviceIndex = GetDeviceIndex(motionEvent.getDeviceId(), motionEvent.getSource());
        if (iGetDeviceIndex == -1) {
            iGetDeviceIndex = GetFreeIndex(motionEvent.getDeviceId(), motionEvent.getDevice() != null ? motionEvent.getDevice().getSources() : 0);
            if (iGetDeviceIndex == -1) {
                if ((motionEvent.getSource() & 16) != 0) {
                    System.out.println("********************ERROR********* cannot assign controller MotionEvent " + motionEvent);
                }
                return super.onGenericMotionEvent(motionEvent);
            }
        }
        if (this.GamePads[iGetDeviceIndex].isXperia) {
            return false;
        }
        if ((motionEvent.getSource() & 16) == 0 || motionEvent.getAction() != 2) {
            return super.onGenericMotionEvent(motionEvent);
        }
        if (this.GamePads[iGetDeviceIndex].mLastGamepadInputDevice == null || this.GamePads[iGetDeviceIndex].mLastGamepadInputDevice.getId() != motionEvent.getDeviceId()) {
            this.GamePads[iGetDeviceIndex].mLastGamepadInputDevice = motionEvent.getDevice();
            if (this.GamePads[iGetDeviceIndex].mLastGamepadInputDevice == null) {
                return false;
            }
            GamePad gamePad = this.GamePads[iGetDeviceIndex];
            gamePad.GamepadType = -1;
            gamePad.mightBeNyko = false;
            if (gamePad.mLastGamepadInputDevice.getName().contains("NYKO")) {
                this.GamePads[iGetDeviceIndex].GamepadType = OSGT_Nyko;
            } else {
                this.GamePads[iGetDeviceIndex].mLastGamepadInputDevice.getName().contains("Broadcom Bluetooth HID");
                InputDevice.MotionRange motionRange = this.GamePads[iGetDeviceIndex].mLastGamepadInputDevice.getMotionRange(22);
                InputDevice.MotionRange motionRange2 = this.GamePads[iGetDeviceIndex].mLastGamepadInputDevice.getMotionRange(23);
                if (motionRange != null && motionRange2 != null) {
                    GamePad gamePad2 = this.GamePads[iGetDeviceIndex];
                    gamePad2.mightBeNyko = true;
                    gamePad2.NykoCheckHacks = 0;
                }
            }
        }
        GamePad gamePad3 = this.GamePads[iGetDeviceIndex];
        int i9 = gamePad3.GamepadType;
        if (i9 == -1 || i9 == OSGT_AmazonRemote || i9 == 3) {
            gamePad3.mLastGamepadInputDevice = motionEvent.getDevice();
            String name = this.GamePads[iGetDeviceIndex].mLastGamepadInputDevice.getName();
            if (name.contains("Thunder") || name.contains("Amazon Fire Game Controller")) {
                GamePad gamePad4 = this.GamePads[iGetDeviceIndex];
                gamePad4.GamepadType = OSGT_AmazonGamepad;
                gamePad4.GamepadButtonMask = 0;
                gamePad4.lastConnect = SystemClock.uptimeMillis();
                System.out.println("Setting GamepadType to Amazon Controller");
            }
        }
        int i10 = this.GamePads[iGetDeviceIndex].GamepadType;
        if (i10 == -1 || i10 == 3) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            GamePad gamePad5 = this.GamePads[iGetDeviceIndex];
            if (jUptimeMillis - gamePad5.lastDisconnect < 250) {
                return false;
            }
            try {
                gamePad5.mLastGamepadInputDevice = motionEvent.getDevice();
                Log.e(TAG, "FIXME! Received joystick event without a valid joystick. " + this.GamePads[iGetDeviceIndex].mLastGamepadInputDevice);
                GamePad gamePad6 = this.GamePads[iGetDeviceIndex];
                gamePad6.GamepadType = 0;
                if (this.IsAndroidTV) {
                    gamePad6.GamepadType = OSGT_AndroidTV;
                }
                if (gamePad6.mLastGamepadInputDevice != null) {
                    Log.i(TAG, "mLastGamepadInputDevice.getName() " + this.GamePads[iGetDeviceIndex].mLastGamepadInputDevice.getName());
                    if (this.GamePads[iGetDeviceIndex].mLastGamepadInputDevice.getName().contains("PLAYSTATION")) {
                        GamePad gamePad7 = this.GamePads[iGetDeviceIndex];
                        gamePad7.is360 = false;
                        if (!gamePad7.reportPS3as360) {
                            gamePad7.GamepadType = 8;
                        }
                    } else {
                        this.GamePads[iGetDeviceIndex].is360 = true;
                    }
                }
                GamePad gamePad8 = this.GamePads[iGetDeviceIndex];
                gamePad8.GamepadButtonMask = 0;
                gamePad8.lastConnect = SystemClock.uptimeMillis();
            } catch (Exception unused) {
            }
        }
        int historySize = motionEvent.getHistorySize();
        for (int i11 = 0; i11 < historySize; i11++) {
            processJoystickInput(motionEvent, i11);
        }
        processJoystickInput(motionEvent, -1);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x0185  */
    /* JADX WARN: Code duplicated, block: B:102:0x0187  */
    /* JADX WARN: Code duplicated, block: B:97:0x017c  */
    /* JADX WARN: Code duplicated, block: B:98:0x017e  */
    @Override // com.nvidia.devtech.NvEventQueueActivity, d.p, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i9, KeyEvent keyEvent) {
        int i10;
        int i11;
        PrintStream printStream;
        String str;
        int i12 = i9;
        int iGetDeviceIndex = GetDeviceIndex(keyEvent.getDeviceId(), keyEvent.getSource());
        if (iGetDeviceIndex == -1) {
            if (keyEvent.getDevice() != null) {
                keyEvent.getDevice().getSources();
            }
            iGetDeviceIndex = GetFreeIndex(keyEvent.getDeviceId(), keyEvent.getDevice().getSources());
            if (iGetDeviceIndex == -1) {
                if ((keyEvent.getSource() & 16) != 0) {
                    System.out.println("********************ERROR********* cannot assign controller keyEvent " + keyEvent);
                }
                return super.onKeyDown(i9, keyEvent);
            }
        }
        GamePad gamePad = this.GamePads[iGetDeviceIndex];
        int i13 = 1;
        try {
            if (!gamePad.isXperia && keyEvent.getDeviceId() > 0 && gamePad.GamepadType != OSGT_AmazonRemote) {
                boolean z = (i12 >= OSGT_MogaPro && i12 <= 16) || (i12 >= 20 && i12 <= 22) || ((i12 >= 37 && i12 <= 40) || i12 == 47 || i12 == 29 || i12 == 32 || i12 == 51);
                if (keyEvent.getDevice() != null && (keyEvent.getDevice().getSources() & 16) != 0) {
                    int i14 = gamePad.GamepadType;
                    if (i14 == -1 || i14 == 3) {
                        gamePad.GamepadType = 5;
                    }
                } else if (z || (keyEvent.getDevice() != null && (keyEvent.getDevice().getName().equals("GS controller") || keyEvent.getDevice().getName().equals("Broadcom Bluetooth HID")))) {
                    gamePad.GamepadType = 3;
                }
            }
        } catch (Exception | NoSuchMethodError unused) {
        }
        if (keyEvent.getDevice() != null && ((i11 = gamePad.GamepadType) == -1 || i11 == OSGT_AmazonGamepad || i11 == OSGT_AmazonRemote || i11 == 3)) {
            gamePad.mLastGamepadInputDevice = keyEvent.getDevice();
            if (gamePad.mLastGamepadInputDevice != null) {
                String name = gamePad.mLastGamepadInputDevice.getName();
                if (gamePad.GamepadType != OSGT_AmazonGamepad && (name.contains("Thunder") || name.contains("Amazon Fire Game Controller"))) {
                    gamePad.GamepadType = OSGT_AmazonGamepad;
                    gamePad.lastConnect = SystemClock.uptimeMillis();
                    printStream = System.out;
                    str = "Setting GamepadType to Amazon Controller onKeyDown";
                } else if (gamePad.GamepadType != OSGT_AmazonRemote && gamePad.mLastGamepadInputDevice.getName().equals("Amazon")) {
                    gamePad.GamepadType = OSGT_AmazonRemote;
                    gamePad.lastConnect = SystemClock.uptimeMillis();
                    printStream = System.out;
                    str = "Setting GamepadType to Amazon Remote";
                }
                printStream.println(str);
            }
        }
        switch (i12) {
            case 96:
                if (!gamePad.is360) {
                    i10 = 4;
                } else {
                    i10 = 1;
                }
                break;
            case 97:
                if (!gamePad.is360) {
                    i10 = 8;
                } else {
                    i10 = 2;
                }
                break;
            case 98:
            case 101:
            default:
                i10 = 0;
                break;
            case 99:
                if (!gamePad.is360) {
                    i10 = 1;
                } else {
                    i10 = 4;
                }
                break;
            case 100:
                if (!gamePad.is360) {
                    i10 = 2;
                } else {
                    i10 = 8;
                }
                break;
            case 102:
                i10 = 64;
                break;
            case BuildConfig.VERSION_CODE /* 103 */:
                i10 = OSX360_R1;
                break;
            case 104:
                gamePad.GamepadAxes[4] = 1.0f;
                i10 = 0;
                break;
            case ModuleDescriptor.MODULE_VERSION /* 105 */:
                gamePad.GamepadAxes[5] = 1.0f;
                i10 = 0;
                break;
            case 106:
                i10 = 4096;
                break;
            case 107:
                i10 = 8192;
                break;
            case 108:
                i10 = 16;
                break;
            case 109:
                i10 = 32;
                break;
        }
        if (i10 == 0 && !gamePad.isXperia) {
            switch (i12) {
                case 19:
                    i10 = OSX360_DPADUP;
                    break;
                case 20:
                    i10 = OSX360_DPADDOWN;
                    break;
                case 21:
                    i10 = OSX360_DPADLEFT;
                    break;
                case 22:
                    i10 = OSX360_DPADRIGHT;
                    break;
                case 23:
                    i10 = 1;
                    break;
            }
            if (i10 != 0) {
                gamePad.GamepadDpadHack = 1;
            }
        }
        if (i10 != 0 || !gamePad.isXperia || gamePad.GamepadType == -1) {
            i13 = i10;
        } else if (i12 == 4) {
            i13 = keyEvent.getScanCode() == 158 ? 16386 : 2;
        } else if (i12 == 82) {
            i13 = keyEvent.getScanCode() == 226 ? 36864 : 4096;
        } else if (i12 != 84) {
            switch (i12) {
                case 19:
                    i13 = OSX360_DPADUP;
                    break;
                case 20:
                    i13 = OSX360_DPADDOWN;
                    break;
                case 21:
                    i13 = OSX360_DPADLEFT;
                    break;
                case 22:
                    i13 = OSX360_DPADRIGHT;
                    break;
                case 23:
                    break;
                default:
                    i13 = i10;
                    break;
            }
        } else {
            i13 = 8192;
        }
        if (gamePad.GamepadType == 3) {
            if (i12 == 111) {
                i13 |= 32;
                i12 = 109;
            } else if (i12 == 66) {
                i13 |= 16;
                i12 = 108;
            }
        }
        if (i13 != 0 && SystemClock.uptimeMillis() - gamePad.lastConnect > 1000) {
            gamePad.GamepadButtonMask |= i13;
        }
        return super.onKeyDown(i12, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    @Override // b4.f
    public void onKeyEvent(j jVar) {
        int i9 = 16;
        int iGetDeviceIndex = GetDeviceIndex(jVar.f2315t, 16);
        if (iGetDeviceIndex != -1) {
            GamePad gamePad = this.GamePads[iGetDeviceIndex];
            int i10 = gamePad.GamepadType;
            if (i10 != 2 && i10 != OSGT_MogaPro) {
                gamePad.GamepadType = GetMogaControllerType(iGetDeviceIndex);
            }
            int i11 = jVar.f2331u;
            if (i11 == 96) {
                i9 = 1;
            } else if (i11 == 97) {
                i9 = 2;
            } else if (i11 == 99) {
                i9 = 4;
            } else if (i11 != 100) {
                switch (i11) {
                    case 19:
                        if (gamePad.GamepadType != OSGT_MogaPro) {
                            i9 = 0;
                        } else {
                            i9 = OSX360_DPADUP;
                        }
                        break;
                    case 20:
                        if (gamePad.GamepadType != OSGT_MogaPro) {
                            i9 = 0;
                        } else {
                            i9 = OSX360_DPADDOWN;
                        }
                        break;
                    case 21:
                        if (gamePad.GamepadType != OSGT_MogaPro) {
                            i9 = 0;
                        } else {
                            i9 = OSX360_DPADLEFT;
                        }
                        break;
                    case 22:
                        if (gamePad.GamepadType != OSGT_MogaPro) {
                            i9 = 0;
                        } else {
                            i9 = OSX360_DPADRIGHT;
                        }
                        break;
                    default:
                        switch (i11) {
                            case 102:
                                i9 = 64;
                                break;
                            case BuildConfig.VERSION_CODE /* 103 */:
                                i9 = OSX360_R1;
                                break;
                            case 104:
                                gamePad.GamepadAxes[4] = 0.0f;
                                i9 = 0;
                                break;
                            case ModuleDescriptor.MODULE_VERSION /* 105 */:
                                gamePad.GamepadAxes[5] = 0.0f;
                                i9 = 0;
                                break;
                            case 106:
                                i9 = 4096;
                                break;
                            case 107:
                                i9 = 8192;
                                break;
                            case 108:
                                break;
                            case 109:
                                i9 = 32;
                                break;
                            default:
                                System.out.println("onKeyEvent " + i11);
                                i9 = 0;
                                break;
                        }
                        break;
                }
            } else {
                i9 = 8;
            }
            System.out.println("onKeyEvent " + i11);
            if (i9 != 0) {
                gamePad.GamepadButtonMask = jVar.f2332v == 0 ? gamePad.GamepadButtonMask | i9 : gamePad.GamepadButtonMask & (~i9);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0080  */
    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    @Override // com.nvidia.devtech.NvEventQueueActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i9, KeyEvent keyEvent) {
        int iGetDeviceIndex = GetDeviceIndex(keyEvent.getDeviceId(), keyEvent.getSource());
        int i10 = 0;
        if (iGetDeviceIndex == -1) {
            iGetDeviceIndex = GetFreeIndex(keyEvent.getDeviceId(), keyEvent.getDevice() != null ? keyEvent.getDevice().getSources() : 0);
            if (iGetDeviceIndex == -1) {
                if ((keyEvent.getSource() & 16) != 0) {
                    System.out.println("********************ERROR********* cannot assign controller keyEvent " + keyEvent);
                }
                return super.onKeyUp(i9, keyEvent);
            }
        }
        GamePad gamePad = this.GamePads[iGetDeviceIndex];
        int i11 = 4096;
        switch (i9) {
            case 96:
                if (!gamePad.is360) {
                    i10 = 4;
                } else {
                    i10 = 1;
                }
                break;
            case 97:
                if (!gamePad.is360) {
                    i10 = 8;
                } else {
                    i10 = 2;
                }
                break;
            case 99:
                if (!gamePad.is360) {
                    i10 = 1;
                } else {
                    i10 = 4;
                }
                break;
            case 100:
                if (!gamePad.is360) {
                    i10 = 2;
                } else {
                    i10 = 8;
                }
                break;
            case 102:
                i10 = 64;
                break;
            case BuildConfig.VERSION_CODE /* 103 */:
                i10 = OSX360_R1;
                break;
            case 104:
                gamePad.GamepadAxes[4] = 0.0f;
                break;
            case ModuleDescriptor.MODULE_VERSION /* 105 */:
                gamePad.GamepadAxes[5] = 0.0f;
                break;
            case 106:
                i10 = 4096;
                break;
            case 107:
                i10 = 8192;
                break;
            case 108:
                i10 = 16;
                break;
            case 109:
                i10 = 32;
                break;
        }
        if (i10 == 0 && !gamePad.isXperia) {
            switch (i9) {
                case 19:
                    i10 = OSX360_DPADUP;
                    break;
                case 20:
                    i10 = OSX360_DPADDOWN;
                    break;
                case 21:
                    i10 = OSX360_DPADLEFT;
                    break;
                case 22:
                    i10 = OSX360_DPADRIGHT;
                    break;
                case 23:
                    i10 = 1;
                    break;
            }
            if (i10 != 0) {
                gamePad.GamepadDpadHack = 1;
            }
        }
        if (i10 != 0 || !gamePad.isXperia || gamePad.GamepadType == -1) {
            i11 = i10;
        } else if (i9 == 4) {
            i11 = keyEvent.getScanCode() == 158 ? 16386 : 2;
        } else if (i9 != 82) {
            if (i9 != 84) {
                switch (i9) {
                    case 19:
                        i11 = OSX360_DPADUP;
                        break;
                    case 20:
                        i11 = OSX360_DPADDOWN;
                        break;
                    case 21:
                        i11 = OSX360_DPADLEFT;
                        break;
                    case 22:
                        i11 = OSX360_DPADRIGHT;
                        break;
                    case 23:
                        i11 = 1;
                        break;
                    default:
                        i11 = i10;
                        break;
                }
            } else {
                i11 = 8192;
            }
        } else if (keyEvent.getScanCode() == 226) {
            i11 = 36864;
        }
        if (gamePad.GamepadType == 3) {
            if (i9 == 111) {
                i11 |= 32;
                i9 = 109;
            } else if (i9 == 66) {
                i11 |= 16;
                i9 = 108;
            }
        }
        if (i11 != 0) {
            gamePad.GamepadButtonMask &= ~i11;
        }
        return super.onKeyUp(i9, keyEvent);
    }

    @Override // b4.f
    public void onMotionEvent(k kVar) {
        int iGetDeviceIndex = GetDeviceIndex(kVar.f2315t, 16);
        if (iGetDeviceIndex != -1) {
            GamePad gamePad = this.GamePads[iGetDeviceIndex];
            int i9 = gamePad.GamepadType;
            if (i9 != 2 && i9 != OSGT_MogaPro) {
                gamePad.GamepadType = GetMogaControllerType(iGetDeviceIndex);
            }
            gamePad.mobiX = GetWithDeadZone(kVar.a(0));
            float fGetWithDeadZone = GetWithDeadZone(kVar.a(1));
            gamePad.mobiY = fGetWithDeadZone;
            float[] fArr = gamePad.GamepadAxes;
            fArr[0] = gamePad.mobiX;
            fArr[1] = fGetWithDeadZone;
            fArr[2] = GetWithDeadZone(kVar.a(OSGT_AmazonRemote));
            gamePad.GamepadAxes[3] = GetWithDeadZone(kVar.a(14));
        }
    }

    @Override // b4.f
    public void onStateEvent(l lVar) {
        int iGetDeviceIndex = GetDeviceIndex(lVar.f2315t, 16);
        PrintStream printStream = System.out;
        StringBuilder sb = new StringBuilder("onStateEvent ");
        sb.append(lVar);
        sb.append(" getState ");
        int i9 = lVar.f2335u;
        sb.append(i9);
        sb.append(" action ");
        int i10 = lVar.f2336v;
        sb.append(i10);
        printStream.println(sb.toString());
        if (i9 == 1) {
            if (i10 == 0) {
                if (iGetDeviceIndex > -1) {
                    GamePad gamePad = this.GamePads[iGetDeviceIndex];
                    gamePad.GamepadType = -1;
                    gamePad.active = false;
                    return;
                }
                return;
            }
            if (i10 != 1) {
                return;
            }
            int iGetFreeIndex = GetFreeIndex(lVar.f2315t, 16);
            if (iGetDeviceIndex != -1 || iGetFreeIndex <= -1) {
                return;
            }
            this.GamePads[iGetFreeIndex].GamepadType = GetMogaControllerType(iGetFreeIndex);
        }
    }

    @Override // com.wardrumstudios.utils.WarBase, com.nvidia.devtech.NvEventQueueActivity, android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iGetDeviceIndex = GetDeviceIndex(motionEvent.getDeviceId(), motionEvent.getSource());
        if (iGetDeviceIndex == -1) {
            iGetDeviceIndex = GetFreeIndex(motionEvent.getDeviceId(), motionEvent.getDevice() != null ? motionEvent.getDevice().getSources() : 0);
            if (iGetDeviceIndex == -1) {
                if ((motionEvent.getSource() & 16) != 0) {
                    System.out.println("********************ERROR********* cannot assign controller - onTouchEvent " + motionEvent);
                }
                return super.onTouchEvent(motionEvent);
            }
        }
        ClearBadJoystickAxis(this.GamePads[iGetDeviceIndex]);
        if (motionEvent.getSource() != 1048584) {
            return super.onTouchEvent(motionEvent);
        }
        int pointerCount = motionEvent.getPointerCount();
        int i9 = 0;
        int x8 = 0;
        int y8 = 0;
        int x9 = 0;
        int y9 = 0;
        for (int i10 = 0; i10 < pointerCount; i10++) {
            motionEvent.getPointerId(i10);
            if (i9 == 0) {
                i9++;
                x8 = (int) motionEvent.getX(i10);
                y8 = (int) motionEvent.getY(i10);
            } else if (i9 == 1) {
                i9++;
                x9 = (int) motionEvent.getX(i10);
                y9 = (int) motionEvent.getY(i10);
            }
        }
        TouchpadEvent(motionEvent.getAction(), i9, x8, y8, x9, y9);
        return true;
    }

    public native boolean processTouchpadAsPointer(ViewParent viewParent, boolean z);
}
