package ov;

import com.google.protobuf.i;
import pv.p;

/* JADX INFO: compiled from: IndexByteEncoder.java */
/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f59036a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f59037b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f59038c = new b();

    /* JADX INFO: compiled from: IndexByteEncoder.java */
    class a extends ov.b {
        a() {
        }

        @Override // ov.b
        public void a(i iVar) {
            d.this.f59036a.g(iVar);
        }

        @Override // ov.b
        public void b(double d11) {
            d.this.f59036a.i(d11);
        }

        @Override // ov.b
        public void c() {
            d.this.f59036a.m();
        }

        @Override // ov.b
        public void d(long j11) {
            d.this.f59036a.q(j11);
        }

        @Override // ov.b
        public void e(String str) {
            d.this.f59036a.u(str);
        }
    }

    /* JADX INFO: compiled from: IndexByteEncoder.java */
    class b extends ov.b {
        b() {
        }

        @Override // ov.b
        public void a(i iVar) {
            d.this.f59036a.h(iVar);
        }

        @Override // ov.b
        public void b(double d11) {
            d.this.f59036a.j(d11);
        }

        @Override // ov.b
        public void c() {
            d.this.f59036a.n();
        }

        @Override // ov.b
        public void d(long j11) {
            d.this.f59036a.r(j11);
        }

        @Override // ov.b
        public void e(String str) {
            d.this.f59036a.v(str);
        }
    }

    public ov.b b(p.c.a aVar) {
        return aVar.equals(p.c.a.DESCENDING) ? this.f59038c : this.f59037b;
    }

    public byte[] c() {
        return this.f59036a.a();
    }
}
