package zx;

import java.util.Map;

/* JADX INFO: compiled from: Matcher.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f93747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f93748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Integer> f93749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f93750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f93751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f93752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f93753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f93754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f93755i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f93756j;

    private h(k kVar) {
        if (kVar == null) {
            throw new NullPointerException("pattern is null");
        }
        this.f93747a = kVar;
        m mVarE = kVar.e();
        int iE = mVarE.e();
        this.f93750d = iE;
        this.f93748b = new int[(iE * 2) + 2];
        this.f93749c = mVarE.f93787k;
    }

    private boolean b(int i11, int i12) {
        if (!this.f93747a.e().d(this.f93751e, i11, this.f93752f, i12, this.f93748b, 1)) {
            return false;
        }
        this.f93754h = true;
        this.f93755i = false;
        this.f93756j = i12;
        return true;
    }

    private h f(i iVar) {
        if (iVar == null) {
            throw new NullPointerException("input is null");
        }
        this.f93751e = iVar;
        d();
        return this;
    }

    public boolean a() {
        int i11;
        if (this.f93754h) {
            int[] iArr = this.f93748b;
            i11 = iArr[1];
            if (iArr[0] == i11) {
                i11++;
            }
        } else {
            i11 = 0;
        }
        return b(i11, 0);
    }

    public boolean c() {
        return b(0, 2);
    }

    public h d() {
        this.f93752f = this.f93751e.d();
        this.f93753g = 0;
        this.f93754h = false;
        this.f93755i = false;
        return this;
    }

    public h e(CharSequence charSequence) {
        return f(i.e(charSequence));
    }

    h(k kVar, CharSequence charSequence) {
        this(kVar);
        e(charSequence);
    }
}
