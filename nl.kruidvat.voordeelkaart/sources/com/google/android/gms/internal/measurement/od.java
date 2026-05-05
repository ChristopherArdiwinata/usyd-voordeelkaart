package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class od extends IllegalArgumentException {
    od(int i11, int i12) {
        super(t9.a(i12, i11, (byte) 32, "Unpaired surrogate at index ", " of "));
    }
}
