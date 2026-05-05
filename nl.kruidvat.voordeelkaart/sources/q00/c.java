package q00;

import com.ovolab.criteo.ASWCriteo;
import com.ovolab.criteo.repository.CriteoRepository;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends kotlin.coroutines.jvm.internal.m implements z30.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f62180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f62181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CriteoRepository f62182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String[] f62183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String[] f62184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f62185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Double[] f62186g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer[] f62187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f62188i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f62189j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f62190k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f62191l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ASWCriteo f62192m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String[] f62193n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String[] f62194o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f62195p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Double[] f62196q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Integer[] f62197r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ASWCriteo aSWCriteo, String[] strArr, String[] strArr2, String str, Double[] dArr, Integer[] numArr, Continuation continuation) {
        super(1, continuation);
        this.f62192m = aSWCriteo;
        this.f62193n = strArr;
        this.f62194o = strArr2;
        this.f62195p = str;
        this.f62196q = dArr;
        this.f62197r = numArr;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation create(Continuation continuation) {
        return new c(this.f62192m, this.f62193n, this.f62194o, this.f62195p, this.f62196q, this.f62197r, continuation);
    }

    @Override // z30.l
    public final Object invoke(Object obj) {
        return ((c) create((Continuation) obj)).invokeSuspend(j0.f45804a);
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
        throw new UnsupportedOperationException("Method not decompiled: q00.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
