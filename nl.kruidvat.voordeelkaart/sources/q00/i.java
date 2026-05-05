package q00;

import com.ovolab.criteo.ASWCriteo;
import com.ovolab.criteo.repository.CriteoRepository;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends kotlin.coroutines.jvm.internal.m implements z30.l {
    public final /* synthetic */ String A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f62236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f62237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CriteoRepository f62238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f62239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f62240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f62241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f62242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f62243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f62244i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double f62245j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double f62246k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f62247l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f62248m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ASWCriteo f62249n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f62250o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f62251p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f62252q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ double f62253r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ String f62254x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ double f62255y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ASWCriteo aSWCriteo, int i11, String str, String str2, double d11, String str3, double d12, String str4, Continuation continuation) {
        super(1, continuation);
        this.f62249n = aSWCriteo;
        this.f62250o = i11;
        this.f62251p = str;
        this.f62252q = str2;
        this.f62253r = d11;
        this.f62254x = str3;
        this.f62255y = d12;
        this.A = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation create(Continuation continuation) {
        return new i(this.f62249n, this.f62250o, this.f62251p, this.f62252q, this.f62253r, this.f62254x, this.f62255y, this.A, continuation);
    }

    @Override // z30.l
    public final Object invoke(Object obj) {
        return ((i) create((Continuation) obj)).invokeSuspend(j0.f45804a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x016b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q00.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
