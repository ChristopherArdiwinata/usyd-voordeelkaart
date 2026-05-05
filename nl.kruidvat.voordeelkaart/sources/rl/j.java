package rl;

import android.content.Context;
import com.adyen.threeds2.R;
import f70.n;
import f70.p;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.u;

/* JADX INFO: compiled from: PermissionHandlerExtension.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a$\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0080@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lvf/d;", "Landroid/content/Context;", "context", "", "requiredPermission", "Lrl/k;", "a", "(Lvf/d;Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui-core_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: compiled from: PermissionHandlerExtension.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"rl/j$a", "Lsf/f;", "", "requestedPermission", "Ll30/j0;", "a", "(Ljava/lang/String;)V", "c", "b", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements sf.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f66000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n<k> f66001b;

        /* JADX WARN: Multi-variable type inference failed */
        a(String str, n<? super k> nVar) {
            this.f66000a = str;
            this.f66001b = nVar;
        }

        @Override // sf.f
        public void a(String requestedPermission) {
            s.i(requestedPermission, "requestedPermission");
            if (s.e(requestedPermission, this.f66000a)) {
                n<k> nVar = this.f66001b;
                u.Companion companion = u.INSTANCE;
                nVar.resumeWith(u.b(k.PERMISSION_GRANTED));
            } else {
                n<k> nVar2 = this.f66001b;
                u.Companion companion2 = u.INSTANCE;
                nVar2.resumeWith(u.b(k.WRONG_PERMISSION));
            }
        }

        @Override // sf.f
        public void b(String requestedPermission) {
            s.i(requestedPermission, "requestedPermission");
            n<k> nVar = this.f66001b;
            u.Companion companion = u.INSTANCE;
            nVar.resumeWith(u.b(k.PERMISSION_REQUEST_NOT_HANDLED));
        }

        @Override // sf.f
        public void c(String requestedPermission) {
            s.i(requestedPermission, "requestedPermission");
            n<k> nVar = this.f66001b;
            u.Companion companion = u.INSTANCE;
            nVar.resumeWith(u.b(k.PERMISSION_DENIED));
        }
    }

    public static final Object a(vf.d dVar, Context context, String str, Continuation<? super k> continuation) {
        p pVar = new p(q30.b.c(continuation), 1);
        pVar.B();
        if (b7.a.a(context, str) == 0) {
            u.Companion companion = u.INSTANCE;
            pVar.resumeWith(u.b(k.PERMISSION_GRANTED));
        } else {
            dVar.y(context, str, new a(str, pVar));
        }
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            kotlin.coroutines.jvm.internal.h.c(continuation);
        }
        return objU;
    }
}
