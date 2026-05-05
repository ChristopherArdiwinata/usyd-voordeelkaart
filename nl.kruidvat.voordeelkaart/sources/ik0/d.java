package ik0;

import java.io.IOException;
import ve0.e0;

/* JADX INFO: compiled from: ScalarResponseBodyConverters.java */
/* JADX INFO: loaded from: classes6.dex */
final class d implements gk0.h<e0, Character> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final d f38585a = new d();

    d() {
    }

    @Override // gk0.h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Character convert(e0 e0Var) throws IOException {
        String strA = e0Var.A();
        if (strA.length() == 1) {
            return Character.valueOf(strA.charAt(0));
        }
        throw new IOException("Expected body of length 1 for Character conversion but was " + strA.length());
    }
}
