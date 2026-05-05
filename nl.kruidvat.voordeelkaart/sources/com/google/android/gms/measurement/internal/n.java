package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
enum n {
    UNSET('0'),
    REMOTE_DEFAULT('1'),
    REMOTE_DELEGATION('2'),
    MANIFEST('3'),
    INITIALIZATION('4'),
    API('5'),
    CHILD_ACCOUNT('6'),
    TCF('7'),
    REMOTE_ENFORCED_DEFAULT('8'),
    FAILSAFE('9');

    private final char zzk;

    n(char c11) {
        this.zzk = c11;
    }

    public static n a(char c11) {
        for (n nVar : values()) {
            if (nVar.zzk == c11) {
                return nVar;
            }
        }
        return UNSET;
    }

    final /* synthetic */ char b() {
        return this.zzk;
    }
}
