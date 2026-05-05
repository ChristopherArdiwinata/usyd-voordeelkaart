package no;

import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.j;
import com.fasterxml.jackson.core.l;
import com.fasterxml.jackson.core.p;
import java.io.IOException;
import qo.i;

/* JADX INFO: compiled from: JsonGeneratorImpl.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends jo.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected static final int[] f54954q = ko.c.e();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected static final i<p> f54955r = com.fasterxml.jackson.core.e.f14809c;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final ko.f f54956k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int[] f54957l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected int f54958m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected l f54959n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected boolean f54960o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected boolean f54961p;

    public b(ko.f fVar, int i11, j jVar) {
        super(i11, jVar);
        this.f54957l = f54954q;
        this.f54959n = qo.e.f63524h;
        this.f54956k = fVar;
        if (e.b.ESCAPE_NON_ASCII.c(i11)) {
            this.f54958m = 127;
        }
        this.f54961p = e.b.WRITE_HEX_UPPER_CASE.c(i11);
        this.f54960o = !e.b.QUOTE_FIELD_NAMES.c(i11);
    }

    @Override // jo.a, com.fasterxml.jackson.core.e
    public com.fasterxml.jackson.core.e E(e.b bVar) {
        super.E(bVar);
        if (bVar == e.b.QUOTE_FIELD_NAMES) {
            this.f54960o = true;
            return this;
        }
        if (bVar == e.b.WRITE_HEX_UPPER_CASE) {
            this.f54961p = false;
        }
        return this;
    }

    @Override // jo.a
    protected void E2(int i11, int i12) {
        super.E2(i11, i12);
        this.f54960o = !e.b.QUOTE_FIELD_NAMES.c(i11);
        this.f54961p = e.b.WRITE_HEX_UPPER_CASE.c(i11);
    }

    protected void G2(String str) throws IOException {
        e(String.format("Can not %s, expecting field name (context: %s)", str, this.f42424h.k()));
    }

    protected void H2(String str, int i11) throws IOException {
        if (i11 == 0) {
            if (this.f42424h.g()) {
                this.f14811a.e(this);
                return;
            } else {
                if (this.f42424h.h()) {
                    this.f14811a.d(this);
                    return;
                }
                return;
            }
        }
        if (i11 == 1) {
            this.f14811a.c(this);
            return;
        }
        if (i11 == 2) {
            this.f14811a.h(this);
            return;
        }
        if (i11 == 3) {
            this.f14811a.b(this);
        } else if (i11 != 5) {
            f();
        } else {
            G2(str);
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public com.fasterxml.jackson.core.e o0(int i11) {
        if (i11 < 0) {
            i11 = 0;
        }
        this.f54958m = i11;
        return this;
    }

    @Override // com.fasterxml.jackson.core.e
    public com.fasterxml.jackson.core.e r0(l lVar) {
        this.f54959n = lVar;
        return this;
    }
}
