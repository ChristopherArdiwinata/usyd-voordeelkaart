package q00;

import com.ovolab.criteo.ASWCriteo;
import com.ovolab.criteo.repository.CriteoRepository;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends kotlin.coroutines.jvm.internal.m implements z30.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f62223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f62224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CriteoRepository f62225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f62226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f62227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f62228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f62229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f62230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ASWCriteo f62231i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f62232j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ASWCriteo aSWCriteo, String str, Continuation continuation) {
        super(1, continuation);
        this.f62231i = aSWCriteo;
        this.f62232j = str;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation create(Continuation continuation) {
        return new g(this.f62231i, this.f62232j, continuation);
    }

    @Override // z30.l
    public final Object invoke(Object obj) {
        return new g(this.f62231i, this.f62232j, (Continuation) obj).invokeSuspend(j0.f45804a);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0111 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q00.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
