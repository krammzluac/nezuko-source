package x6;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Random;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DatagramSocket f10605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InetAddress f10606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Random f10610f;

    public b(int i9, String str) {
        this.f10605a = null;
        this.f10606b = null;
        this.f10607c = r6."";
        new Random();
        this.f10609e = true;
        r6."windows-1251";
        this.f10610f = new Random();
        this.f10608d = i9;
        try {
            InetAddress byName = InetAddress.getByName(str);
            this.f10606b = byName;
            this.f10607c = byName.getHostAddress();
        } catch (UnknownHostException unused) {
            this.f10609e = false;
            this.f10607c = null;
        }
        try {
            DatagramSocket datagramSocket = new DatagramSocket();
            this.f10605a = datagramSocket;
            datagramSocket.setSoTimeout(2000);
        } catch (SocketException unused2) {
            this.f10609e = false;
            this.f10607c = null;
        }
    }

    public static String a(int i9, ByteBuffer byteBuffer) {
        byte[] bArr = new byte[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            try {
                bArr[i10] = byteBuffer.get();
            } catch (Exception unused) {
            }
        }
        return new String(bArr, r6."windows-1251");
    }

    public final String[] b() {
        String[] strArr = new String[6];
        try {
            DatagramPacket datagramPacketC = c(r6."i");
            try {
                DatagramSocket datagramSocket = this.f10605a;
                if (datagramSocket != null) {
                    datagramSocket.send(datagramPacketC);
                }
            } catch (IOException unused) {
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(e());
            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferWrap.position(11);
            strArr[0] = String.valueOf(byteBufferWrap.get() == 1 ? 1 : 0);
            strArr[1] = String.valueOf((int) byteBufferWrap.getShort());
            strArr[2] = String.valueOf((int) byteBufferWrap.getShort());
            strArr[3] = a(byteBufferWrap.getInt(), byteBufferWrap);
            strArr[4] = a(byteBufferWrap.getInt(), byteBufferWrap);
            strArr[5] = a(byteBufferWrap.getInt(), byteBufferWrap);
            return strArr;
        } catch (Exception unused2) {
            return null;
        }
    }

    public final DatagramPacket c(String str) {
        int i9 = this.f10608d;
        try {
            byte[] bytes = (r6."SAMPzalupa" + str).getBytes(r6."windows-1251");
            StringTokenizer stringTokenizer = new StringTokenizer(this.f10607c, r6.".");
            bytes[4] = (byte) Integer.parseInt(stringTokenizer.nextToken());
            bytes[5] = (byte) Integer.parseInt(stringTokenizer.nextToken());
            bytes[6] = (byte) Integer.parseInt(stringTokenizer.nextToken());
            bytes[7] = (byte) Integer.parseInt(stringTokenizer.nextToken());
            bytes[8] = (byte) (i9 & 255);
            bytes[9] = (byte) ((i9 >> 8) & 255);
            return new DatagramPacket(bytes, bytes.length, this.f10606b, i9);
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean d() {
        byte[] bArrE;
        if (!this.f10609e || this.f10605a == null) {
            return false;
        }
        byte[] bArr = new byte[4];
        this.f10610f.nextBytes(bArr);
        bArr[0] = (byte) ((bArr[0] % 100) + 110);
        bArr[1] = (byte) (bArr[1] % 128);
        bArr[2] = (byte) (bArr[2] % 128);
        bArr[3] = (byte) (bArr[3] % 50);
        try {
            DatagramPacket datagramPacketC = c(r6."p".concat(new String(bArr, r6."windows-1251")));
            try {
                DatagramSocket datagramSocket = this.f10605a;
                if (datagramSocket != null) {
                    datagramSocket.send(datagramPacketC);
                }
            } catch (IOException unused) {
            }
            bArrE = e();
        } catch (UnsupportedEncodingException e9) {
            e9.printStackTrace();
            bArrE = null;
        }
        return bArrE != null && bArrE.length >= 15 && bArrE[10] == 112 && bArrE[11] == bArr[0] && bArrE[12] == bArr[1] && bArrE[13] == bArr[2] && bArrE[14] == bArr[3];
    }

    public final byte[] e() {
        DatagramPacket datagramPacket;
        DatagramSocket datagramSocket = this.f10605a;
        if (datagramSocket == null) {
            return new byte[3072];
        }
        DatagramPacket datagramPacket2 = null;
        try {
            datagramPacket = new DatagramPacket(new byte[3072], 3072);
            try {
                datagramSocket.receive(datagramPacket);
            } catch (IOException unused) {
                datagramPacket2 = datagramPacket;
                datagramPacket = datagramPacket2;
            }
        } catch (IOException unused2) {
        }
        return datagramPacket.getData();
    }
}
