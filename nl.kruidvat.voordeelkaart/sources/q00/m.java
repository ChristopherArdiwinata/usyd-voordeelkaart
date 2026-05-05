package q00;

import com.ovolab.criteo.ASWCriteo;
import com.ovolab.criteo.repository.CriteoRepository;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: loaded from: classes5.dex */
public final class m extends kotlin.coroutines.jvm.internal.m implements z30.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f62281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f62282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CriteoRepository f62283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String[] f62284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f62285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Double[] f62286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer[] f62287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f62288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f62289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f62290j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f62291k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f62292l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ASWCriteo f62293m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String[] f62294n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f62295o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Double[] f62296p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Integer[] f62297q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f62298r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ASWCriteo aSWCriteo, String[] strArr, String str, Double[] dArr, Integer[] numArr, String str2, Continuation continuation) {
        super(1, continuation);
        this.f62293m = aSWCriteo;
        this.f62294n = strArr;
        this.f62295o = str;
        this.f62296p = dArr;
        this.f62297q = numArr;
        this.f62298r = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation create(Continuation continuation) {
        return new m(this.f62293m, this.f62294n, this.f62295o, this.f62296p, this.f62297q, this.f62298r, continuation);
    }

    @Override // z30.l
    public final Object invoke(Object obj) {
        return ((m) create((Continuation) obj)).invokeSuspend(j0.f45804a);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0144 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q00.m.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
