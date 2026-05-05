package qm;

import hm.a0;

/* JADX INFO: compiled from: ShapeTrimPath.java */
/* JADX INFO: loaded from: classes3.dex */
public class t implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f63476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f63477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pm.b f63478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final pm.b f63479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final pm.b f63480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f63481f;

    /* JADX INFO: compiled from: ShapeTrimPath.java */
    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static a b(int i11) {
            if (i11 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i11 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i11);
        }
    }

    public t(String str, a aVar, pm.b bVar, pm.b bVar2, pm.b bVar3, boolean z11) {
        this.f63476a = str;
        this.f63477b = aVar;
        this.f63478c = bVar;
        this.f63479d = bVar2;
        this.f63480e = bVar3;
        this.f63481f = z11;
    }

    @Override // qm.c
    public jm.c a(a0 a0Var, hm.f fVar, rm.b bVar) {
        return new jm.u(bVar, this);
    }

    public pm.b b() {
        return this.f63479d;
    }

    public String c() {
        return this.f63476a;
    }

    public pm.b d() {
        return this.f63480e;
    }

    public pm.b e() {
        return this.f63478c;
    }

    public a f() {
        return this.f63477b;
    }

    public boolean g() {
        return this.f63481f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f63478c + ", end: " + this.f63479d + ", offset: " + this.f63480e + "}";
    }
}
