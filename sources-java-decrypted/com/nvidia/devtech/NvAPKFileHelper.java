package com.nvidia.devtech;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public class NvAPKFileHelper {
    private static NvAPKFileHelper instance = new NvAPKFileHelper();
    private static final boolean logAssetFiles = false;
    String[] apkFiles;
    int apkCount = 0;
    boolean hasAPKFiles = false;
    int myApkCount = 0;
    private Context context = null;

    private int findInAPKFiles(String str) {
        if (this.myApkCount == 0) {
            return -1;
        }
        String strN = a2.a.n(str, ".mp3");
        int i9 = 0;
        while (true) {
            String[] strArr = this.apkFiles;
            if (i9 >= strArr.length) {
                return -1;
            }
            if (str.compareToIgnoreCase(strArr[i9]) == 0 || strN.compareToIgnoreCase(this.apkFiles[i9]) == 0) {
                str.compareTo(this.apkFiles[i9]);
                return i9;
            }
            i9++;
        }
    }

    public static NvAPKFileHelper getInstance() {
        return instance;
    }

    public void AddAssetFile(String str) {
        String[] strArr = this.apkFiles;
        int i9 = this.myApkCount;
        this.myApkCount = i9 + 1;
        strArr[i9] = str;
    }

    public void GetAssetList() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.context.getAssets().open("assetfile.txt")));
            int i9 = Integer.parseInt(bufferedReader.readLine());
            this.myApkCount = 0;
            if (i9 <= 0) {
                return;
            }
            this.apkFiles = new String[i9];
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return;
                }
                String[] strArr = this.apkFiles;
                int i10 = this.myApkCount;
                this.myApkCount = i10 + 1;
                strArr[i10] = line;
            }
        } catch (Exception unused) {
            AssetManager assets = this.context.getAssets();
            getDirectoryListing(assets, "", 0);
            getDirectoryListing(assets, "", this.apkCount);
        }
    }

    public void closeFileAndroid(NvAPKFile nvAPKFile) {
        try {
            nvAPKFile.is.close();
        } catch (IOException unused) {
        }
        nvAPKFile.data = new byte[0];
        nvAPKFile.is = null;
    }

    public int getDirectoryListing(AssetManager assetManager, String str, int i9) {
        try {
            if (this.apkFiles == null && i9 > 0) {
                this.apkFiles = new String[i9];
            }
            String[] list = assetManager.list(str);
            if (list.length == 0) {
                if (i9 > 0) {
                    AddAssetFile(str);
                } else {
                    this.apkCount++;
                }
            }
            for (int i10 = 0; i10 < list.length; i10++) {
                if (list[i10].indexOf(46) == -1) {
                    getDirectoryListing(assetManager, str.length() > 0 ? str + "/" + list[i10] : list[i10], i9);
                } else if (i9 > 0) {
                    AddAssetFile(str.length() > 0 ? str + "/" + list[i10] : list[i10]);
                } else {
                    this.apkCount++;
                }
            }
        } catch (Exception e9) {
            System.out.println("ERROR: getDirectoryListing " + e9.getMessage());
        }
        return 0;
    }

    public NvAPKFile openFileAndroid(String str) {
        if (!this.hasAPKFiles) {
            this.apkCount = 0;
            this.apkFiles = null;
            GetAssetList();
            this.hasAPKFiles = true;
        }
        int iFindInAPKFiles = findInAPKFiles(str);
        if (iFindInAPKFiles == -1) {
            return null;
        }
        NvAPKFile nvAPKFile = new NvAPKFile();
        nvAPKFile.is = null;
        nvAPKFile.length = 0;
        nvAPKFile.position = 0;
        nvAPKFile.bufferSize = 0;
        try {
            InputStream inputStreamOpen = this.context.getAssets().open(this.apkFiles[iFindInAPKFiles]);
            nvAPKFile.is = inputStreamOpen;
            nvAPKFile.length = inputStreamOpen.available();
            nvAPKFile.is.mark(268435456);
            nvAPKFile.bufferSize = 1024;
            nvAPKFile.data = new byte[1024];
            return nvAPKFile;
        } catch (Exception unused) {
            return null;
        }
    }

    public void readFileAndroid(NvAPKFile nvAPKFile, int i9) {
        if (i9 > nvAPKFile.bufferSize) {
            nvAPKFile.data = new byte[i9];
            nvAPKFile.bufferSize = i9;
        }
        try {
            nvAPKFile.is.read(nvAPKFile.data, 0, i9);
            nvAPKFile.position += i9;
        } catch (IOException unused) {
        }
    }

    public long seekFileAndroid(NvAPKFile nvAPKFile, int i9) {
        long j5 = 0;
        try {
            nvAPKFile.is.reset();
            long jSkip = 0;
            for (int i10 = 128; i9 > 0 && i10 > 0; i10--) {
                try {
                    jSkip = nvAPKFile.is.skip(i9);
                } catch (IOException e9) {
                    e9.printStackTrace();
                }
                j5 += jSkip;
                i9 = (int) (((long) i9) - jSkip);
            }
        } catch (IOException unused) {
        }
        nvAPKFile.position = (int) j5;
        return j5;
    }

    public void setContext(Context context) {
        this.context = context;
    }
}
