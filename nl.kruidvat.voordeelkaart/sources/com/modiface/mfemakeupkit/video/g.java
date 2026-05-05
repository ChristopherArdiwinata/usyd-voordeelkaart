package com.modiface.mfemakeupkit.video;

import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
class g {
    static final int A = 100;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final String f21169o = "video/avc";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f21170p = 15;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f21171q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f21172r = 100;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final String f21175u = "audio/mp4a-latm";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final int f21176v = 44100;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final int f21177w = 64000;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final int f21178x = 1024;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final int f21179y = 25;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final int f21180z = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f21181a = f21169o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f21182b = 15;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f21183c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f21184d = f21173s;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Integer[] f21185e = f21174t;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f21186f = 100;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f21187g = f21175u;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f21188h = f21176v;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f21189i = f21177w;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f21190j = 1024;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f21191k = 25;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f21192l = 100;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f21193m = 100;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int[] f21194n = B;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final int[] f21173s = {8000000, 4000000, 2000000};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final Integer[] f21174t = {0, 2, 1, null};
    static final int[] B = {5, 1, 0};

    g() {
    }

    private MediaFormat a(int i11, int i12) {
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.f21181a, i11, i12);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", this.f21182b);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", this.f21183c);
        return mediaFormatCreateVideoFormat;
    }

    MediaFormat[] a(int i11, int i12, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        if (this.f21185e.length > 0) {
            ArrayList arrayList = new ArrayList();
            int i13 = 0;
            while (true) {
                Integer[] numArr = this.f21185e;
                if (i13 >= numArr.length) {
                    break;
                }
                Integer num = numArr[i13];
                if (num == null || codecCapabilities.getEncoderCapabilities().isBitrateModeSupported(num.intValue())) {
                    arrayList.add(num);
                }
                i13++;
            }
            MediaFormat[] mediaFormatArr = new MediaFormat[this.f21184d.length * arrayList.size()];
            for (int i14 = 0; i14 < this.f21184d.length; i14++) {
                for (int i15 = 0; i15 < arrayList.size(); i15++) {
                    int size = (arrayList.size() * i14) + i15;
                    MediaFormat mediaFormatA = a(i11, i12);
                    mediaFormatArr[size] = mediaFormatA;
                    mediaFormatA.setInteger("bitrate", this.f21184d[i14]);
                    if (arrayList.get(i15) != null) {
                        mediaFormatArr[size].setInteger("bitrate-mode", ((Integer) arrayList.get(i15)).intValue());
                    }
                }
            }
            return mediaFormatArr;
        }
        MediaFormat[] mediaFormatArr2 = new MediaFormat[this.f21184d.length];
        for (int i16 = 0; i16 < this.f21184d.length; i16++) {
            MediaFormat mediaFormatA2 = a(i11, i12);
            mediaFormatArr2[i16] = mediaFormatA2;
            mediaFormatA2.setInteger("bitrate", this.f21184d[i16]);
        }
        return mediaFormatArr2;
    }

    MediaFormat a() {
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(this.f21187g, this.f21188h, 1);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        mediaFormatCreateAudioFormat.setInteger("channel-mask", 16);
        mediaFormatCreateAudioFormat.setInteger("bitrate", this.f21189i);
        mediaFormatCreateAudioFormat.setInteger("channel-count", 1);
        return mediaFormatCreateAudioFormat;
    }
}
