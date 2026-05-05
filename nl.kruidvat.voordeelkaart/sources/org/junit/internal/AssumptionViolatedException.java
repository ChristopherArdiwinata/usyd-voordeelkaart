package org.junit.internal;

import wi0.b;
import wi0.c;
import wi0.d;

/* JADX INFO: loaded from: classes6.dex */
public class AssumptionViolatedException extends RuntimeException implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f59007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f59008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f59009c;

    @Override // wi0.c
    public void a(b bVar) {
        String str = this.f59007a;
        if (str != null) {
            bVar.a(str);
        }
        if (this.f59008b) {
            if (this.f59007a != null) {
                bVar.a(": ");
            }
            bVar.a("got: ");
            bVar.b(this.f59009c);
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return d.k(this);
    }
}
