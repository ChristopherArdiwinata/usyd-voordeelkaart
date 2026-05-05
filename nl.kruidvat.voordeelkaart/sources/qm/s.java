package qm;

import android.graphics.Paint;
import hm.a0;
import java.util.List;

/* JADX INFO: compiled from: ShapeStroke.java */
/* JADX INFO: loaded from: classes3.dex */
public class s implements qm.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f63464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pm.b f63465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<pm.b> f63466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final pm.a f63467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final pm.d f63468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final pm.b f63469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f63470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c f63471h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f63472i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f63473j;

    /* JADX INFO: compiled from: ShapeStroke.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f63474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f63475b;

        static {
            int[] iArr = new int[c.values().length];
            f63475b = iArr;
            try {
                iArr[c.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63475b[c.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63475b[c.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f63474a = iArr2;
            try {
                iArr2[b.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f63474a[b.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f63474a[b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: ShapeStroke.java */
    public enum b {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap b() {
            int i11 = a.f63474a[ordinal()];
            return i11 != 1 ? i11 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    /* JADX INFO: compiled from: ShapeStroke.java */
    public enum c {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join b() {
            int i11 = a.f63475b[ordinal()];
            if (i11 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i11 == 2) {
                return Paint.Join.MITER;
            }
            if (i11 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public s(String str, pm.b bVar, List<pm.b> list, pm.a aVar, pm.d dVar, pm.b bVar2, b bVar3, c cVar, float f11, boolean z11) {
        this.f63464a = str;
        this.f63465b = bVar;
        this.f63466c = list;
        this.f63467d = aVar;
        this.f63468e = dVar;
        this.f63469f = bVar2;
        this.f63470g = bVar3;
        this.f63471h = cVar;
        this.f63472i = f11;
        this.f63473j = z11;
    }

    @Override // qm.c
    public jm.c a(a0 a0Var, hm.f fVar, rm.b bVar) {
        return new jm.t(a0Var, bVar, this);
    }

    public b b() {
        return this.f63470g;
    }

    public pm.a c() {
        return this.f63467d;
    }

    public pm.b d() {
        return this.f63465b;
    }

    public c e() {
        return this.f63471h;
    }

    public List<pm.b> f() {
        return this.f63466c;
    }

    public float g() {
        return this.f63472i;
    }

    public String h() {
        return this.f63464a;
    }

    public pm.d i() {
        return this.f63468e;
    }

    public pm.b j() {
        return this.f63469f;
    }

    public boolean k() {
        return this.f63473j;
    }
}
