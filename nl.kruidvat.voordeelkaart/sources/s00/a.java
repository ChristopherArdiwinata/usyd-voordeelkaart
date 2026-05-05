package s00;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \t2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ls00/a;", "Ls00/b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "()Ljava/lang/String;", "criteo_release"}, k = 1, mv = {1, 9, 0})
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f66899a;

    public a(Context context) {
        s.i(context, "context");
        this.f66899a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // s00.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof s00.c
            if (r0 == 0) goto L13
            r0 = r7
            s00.c r0 = (s00.c) r0
            int r1 = r0.f66902c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f66902c = r1
            goto L18
        L13:
            s00.c r0 = new s00.c
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f66900a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f66902c
            r3 = 1
            java.lang.String r4 = ""
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            l30.v.b(r7)     // Catch: java.lang.Exception -> L67
            goto L49
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L33:
            l30.v.b(r7)
            f70.k0 r7 = f70.e1.b()     // Catch: java.lang.Exception -> L67
            s00.d r2 = new s00.d     // Catch: java.lang.Exception -> L67
            r5 = 0
            r2.<init>(r6, r5)     // Catch: java.lang.Exception -> L67
            r0.f66902c = r3     // Catch: java.lang.Exception -> L67
            java.lang.Object r7 = f70.i.g(r7, r2, r0)     // Catch: java.lang.Exception -> L67
            if (r7 != r1) goto L49
            return r1
        L49:
            java.lang.String r0 = "withContext(...)"
            kotlin.jvm.internal.s.h(r7, r0)     // Catch: java.lang.Exception -> L67
            com.google.android.gms.ads.identifier.AdvertisingIdClient$Info r7 = (com.google.android.gms.ads.identifier.AdvertisingIdClient.Info) r7     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = r7.getId()     // Catch: java.lang.Exception -> L67
            if (r0 != 0) goto L57
            r0 = r4
        L57:
            java.lang.String r1 = "00000000-0000-0000-0000-000000000000"
            boolean r1 = kotlin.jvm.internal.s.e(r0, r1)     // Catch: java.lang.Exception -> L67
            boolean r7 = r7.isLimitAdTrackingEnabled()     // Catch: java.lang.Exception -> L67
            if (r7 != 0) goto L67
            if (r1 == 0) goto L66
            goto L67
        L66:
            return r0
        L67:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: s00.a.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // s00.b
    public String b() {
        return "gaid";
    }
}
