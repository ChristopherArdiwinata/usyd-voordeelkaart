package q00;

import com.ovolab.criteo.ASWCriteo;
import com.ovolab.criteo.repository.CriteoRepository;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends kotlin.coroutines.jvm.internal.m implements z30.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f62201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f62202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CriteoRepository f62203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f62204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String[] f62205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f62206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f62207g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f62208h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f62209i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f62210j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f62211k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f62212l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ASWCriteo f62213m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f62214n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String[] f62215o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f62216p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f62217q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f62218r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ String f62219x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ASWCriteo aSWCriteo, String str, String[] strArr, int i11, String str2, int i12, String str3, Continuation continuation) {
        super(1, continuation);
        this.f62213m = aSWCriteo;
        this.f62214n = str;
        this.f62215o = strArr;
        this.f62216p = i11;
        this.f62217q = str2;
        this.f62218r = i12;
        this.f62219x = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation create(Continuation continuation) {
        return new e(this.f62213m, this.f62214n, this.f62215o, this.f62216p, this.f62217q, this.f62218r, this.f62219x, continuation);
    }

    @Override // z30.l
    public final Object invoke(Object obj) {
        return ((e) create((Continuation) obj)).invokeSuspend(j0.f45804a);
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
        throw new UnsupportedOperationException("Method not decompiled: q00.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
