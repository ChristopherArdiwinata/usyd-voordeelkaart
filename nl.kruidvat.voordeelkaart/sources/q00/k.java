package q00;

import com.ovolab.criteo.ASWCriteo;
import com.ovolab.criteo.repository.CriteoRepository;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends kotlin.coroutines.jvm.internal.m implements z30.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f62259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f62260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CriteoRepository f62261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f62262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String[] f62263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f62264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f62265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f62266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f62267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f62268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f62269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f62270l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ASWCriteo f62271m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f62272n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String[] f62273o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f62274p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f62275q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f62276r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ String f62277x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ASWCriteo aSWCriteo, String str, String[] strArr, int i11, String str2, int i12, String str3, Continuation continuation) {
        super(1, continuation);
        this.f62271m = aSWCriteo;
        this.f62272n = str;
        this.f62273o = strArr;
        this.f62274p = i11;
        this.f62275q = str2;
        this.f62276r = i12;
        this.f62277x = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation create(Continuation continuation) {
        return new k(this.f62271m, this.f62272n, this.f62273o, this.f62274p, this.f62275q, this.f62276r, this.f62277x, continuation);
    }

    @Override // z30.l
    public final Object invoke(Object obj) {
        return ((k) create((Continuation) obj)).invokeSuspend(j0.f45804a);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q00.k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
