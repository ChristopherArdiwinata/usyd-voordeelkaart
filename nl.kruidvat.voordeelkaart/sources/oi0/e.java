package oi0;

import org.bouncycastle.asn1.t;

/* JADX INFO: loaded from: classes6.dex */
class e {
    static t a(String str) {
        if (str.equals("SHA-256")) {
            return qf0.a.f63120c;
        }
        if (str.equals("SHA-512")) {
            return qf0.a.f63124e;
        }
        if (str.equals("SHAKE128")) {
            return qf0.a.f63140m;
        }
        if (str.equals("SHAKE256")) {
            return qf0.a.f63142n;
        }
        throw new IllegalArgumentException("unrecognized digest: " + str);
    }
}
