package com.wardrumstudios.utils;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.SensorEvent;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import com.nvidia.devtech.NvEventQueueActivity;
import i2.h;

/* JADX INFO: loaded from: classes.dex */
public class WarBase extends NvEventQueueActivity {
    private static final String TAG = "WarBase";
    public boolean FinalRelease = false;
    protected UsbManager mUsbManager;
    protected BroadcastReceiver mUsbReceiver;

    public void CreateUSBReceiver() {
        Log.i(TAG, "Creating USB intent receiver");
        this.mUsbReceiver = new BroadcastReceiver() { // from class: com.wardrumstudios.utils.WarBase.1
            /* JADX WARN: Code duplicated, block: B:18:0x005c  */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                byte b9;
                WarBase warBase;
                String name;
                String action = intent.getAction();
                System.out.println("BroadcastReceiver WarMedia Base " + action);
                UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra("device");
                try {
                    switch (action.hashCode()) {
                        case -2114103349:
                            if (!action.equals("android.hardware.usb.action.USB_DEVICE_ATTACHED")) {
                                b9 = -1;
                            } else {
                                b9 = 0;
                            }
                            break;
                        case -1608292967:
                            if (!action.equals("android.hardware.usb.action.USB_DEVICE_DETACHED")) {
                                b9 = -1;
                            } else {
                                b9 = 1;
                            }
                            break;
                        case -301431627:
                            if (!action.equals("android.bluetooth.device.action.ACL_CONNECTED")) {
                                b9 = -1;
                            } else {
                                b9 = 2;
                            }
                            break;
                        case 1821585647:
                            if (!action.equals("android.bluetooth.device.action.ACL_DISCONNECTED")) {
                                b9 = -1;
                            } else {
                                b9 = 3;
                            }
                            break;
                        default:
                            b9 = -1;
                            break;
                    }
                    if (b9 == 0) {
                        Log.i(WarBase.TAG, "BroadcastReceiver -> ACTION_USB_DEVICE_ATTACHED " + usbDevice.toString());
                        WarBase.this.USBDeviceAttached(usbDevice, usbDevice.getDeviceName());
                        return;
                    }
                    if (b9 == 1) {
                        Log.i(WarBase.TAG, "BroadcastReceiver -> ACTION_USB_DEVICE_DETACHED " + usbDevice.toString());
                        WarBase.this.USBDeviceDetached(usbDevice, usbDevice.getDeviceName());
                        return;
                    }
                    if (b9 == 2) {
                        BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                        if (bluetoothDevice != null && h.a(context, "android.permission.BLUETOOTH_CONNECT") == 0) {
                            Log.i(WarBase.TAG, "BroadcastReceiver ACTION_ACL_CONNECTED name " + bluetoothDevice.getName());
                            if (bluetoothDevice.getName() == null || !bluetoothDevice.getName().equals("GS controller")) {
                                return;
                            }
                            warBase = WarBase.this;
                            name = bluetoothDevice.getName();
                        }
                        return;
                    }
                    if (b9 != 3) {
                        Log.i(WarBase.TAG, "BroadcastReceiver -> UNKNOWN ACTION : ".concat(action));
                        return;
                    }
                    BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    if (bluetoothDevice2 != null && h.a(context, "android.permission.BLUETOOTH_CONNECT") == 0) {
                        Log.i(WarBase.TAG, "BroadcastReceiver ACTION_ACL_DISCONNECTED name " + bluetoothDevice2.getName());
                        if (!bluetoothDevice2.getName().equals("GS controller")) {
                            return;
                        }
                        warBase = WarBase.this;
                        name = "";
                    }
                    return;
                    warBase.SetGamepad(name);
                } catch (Exception unused) {
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        registerReceiver(this.mUsbReceiver, intentFilter);
        Log.i(TAG, "Receiver set up");
    }

    public void DestroyUSBReceiver() {
        unregisterReceiver(this.mUsbReceiver);
    }

    public void SetGamepad(String str) {
    }

    public void USBDeviceAttached(UsbDevice usbDevice, String str) {
    }

    public void USBDeviceDetached(UsbDevice usbDevice, String str) {
    }

    @Override // androidx.fragment.app.u, androidx.activity.m, android.app.Activity
    public void onActivityResult(int i9, int i10, Intent intent) {
        super.onActivityResult(i9, i10, intent);
    }

    @Override // com.nvidia.devtech.NvEventQueueActivity, androidx.fragment.app.u, androidx.activity.m, h2.m, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mUsbManager = (UsbManager) getSystemService("usb");
        CreateUSBReceiver();
    }

    @Override // com.nvidia.devtech.NvEventQueueActivity, d.p, androidx.fragment.app.u, android.app.Activity
    public void onDestroy() {
        DestroyUSBReceiver();
        super.onDestroy();
    }

    @Override // com.nvidia.devtech.NvEventQueueActivity, androidx.fragment.app.u, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.nvidia.devtech.NvEventQueueActivity, androidx.fragment.app.u, android.app.Activity
    public void onResume() {
        Intent intent = getIntent();
        String action = intent.getAction();
        Log.i(TAG, "OnResume -> Intent: " + intent);
        UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra("device");
        if (action != null) {
            if (action.equals("android.hardware.usb.action.USB_DEVICE_ATTACHED")) {
                Log.i(TAG, "OnResume -> ACTION_USB_DEVICE_ATTACHED " + usbDevice.toString());
                USBDeviceAttached(usbDevice, usbDevice.getDeviceName());
            } else if (action.equals("android.hardware.usb.action.USB_DEVICE_DETACHED")) {
                Log.i(TAG, "OnResume -> ACTION_USB_DEVICE_DETACHED " + usbDevice.toString());
                USBDeviceDetached(usbDevice, usbDevice.getDeviceName());
            }
        }
        super.onResume();
    }

    @Override // com.nvidia.devtech.NvEventQueueActivity, android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
    }

    @Override // d.p, androidx.fragment.app.u, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // com.nvidia.devtech.NvEventQueueActivity, d.p, androidx.fragment.app.u, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // com.nvidia.devtech.NvEventQueueActivity, android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }
}
