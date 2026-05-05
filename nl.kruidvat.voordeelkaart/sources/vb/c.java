package vb;

import android.content.ActivityNotFoundException;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.savedstate.SavedStateRegistry;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import ch.twint.payment.sdk.exceptions.TwintCodeEmptyOrBlankException;
import ch.twint.payment.sdk.exceptions.TwintMethodCalledBeforeOnCreateException;
import ch.twint.payment.sdk.exceptions.TwintResultPendingException;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.z;
import x60.r;
import z30.l;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t¢\u0006\u0004\b\u000b\u0010\fB)\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t¢\u0006\u0004\b\u000b\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013¨\u0006\u0017"}, d2 = {"Lvb/c;", "", "Lf0/b;", "activityResultCaller", "Landroidx/savedstate/SavedStateRegistry;", "savedStateRegistry", "Lkotlin/Function1;", "Lvb/d;", "Ll30/j0;", "Lch/twint/payment/sdk/TwintPayResultHandler;", "handler", "<init>", "(Lf0/b;Landroidx/savedstate/SavedStateRegistry;Lz30/l;)V", "Landroidx/fragment/app/Fragment;", "fragment", "(Landroidx/fragment/app/Fragment;Lz30/l;)V", "", "code", "d", "(Ljava/lang/String;)V", "e", "ch/twint/payment/sdk/a", "ch/twint/payment/sdk/b", "TwintSDK_release"}, k = 1, mv = {1, 9, 0})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SavedStateRegistry f80418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f80419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f80420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ActivityResultLauncher f80421d;

    public c(f0.b activityResultCaller, SavedStateRegistry savedStateRegistry, l<? super d, j0> handler) {
        s.i(activityResultCaller, "activityResultCaller");
        s.i(savedStateRegistry, "savedStateRegistry");
        s.i(handler, "handler");
        this.f80418a = savedStateRegistry;
        this.f80419b = handler;
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = activityResultCaller.registerForActivityResult(new f(), new ActivityResultCallback() { // from class: vb.a
            @Override // androidx.view.result.ActivityResultCallback
            public final void a(Object obj) {
                c.c(this.f80416a, (d) obj);
            }
        });
        s.h(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.f80421d = activityResultLauncherRegisterForActivityResult;
        savedStateRegistry.c("ch.twint.payment.sdk.saved_state_provider", new SavedStateRegistry.b() { // from class: vb.b
            @Override // androidx.savedstate.SavedStateRegistry.b
            public final Bundle a() {
                return c.a(this.f80417a);
            }
        });
    }

    public static final Bundle a(c this$0) {
        s.i(this$0, "this$0");
        return j7.c.b(z.a("ch.twint.payment.sdk.is_awaiting_result", Boolean.valueOf(this$0.f80420c)));
    }

    public static final void c(c this$0, d dVar) {
        s.i(this$0, "this$0");
        this$0.f80420c = false;
        l lVar = this$0.f80419b;
        s.f(dVar);
        lVar.invoke(dVar);
    }

    public final void b(String str, String str2) throws TwintCodeEmptyOrBlankException, TwintMethodCalledBeforeOnCreateException, TwintResultPendingException {
        try {
            Bundle bundleA = this.f80418a.a("ch.twint.payment.sdk.saved_state_provider");
            boolean z11 = bundleA != null ? bundleA.getBoolean("ch.twint.payment.sdk.is_awaiting_result") : false;
            this.f80420c = z11;
            if (z11) {
                throw new TwintResultPendingException();
            }
            if (r.q0(str)) {
                throw new TwintCodeEmptyOrBlankException();
            }
            try {
                this.f80420c = true;
                this.f80421d.a(new e(str, str2));
            } catch (ActivityNotFoundException unused) {
                this.f80420c = false;
                this.f80419b.invoke(d.TW_B_APP_NOT_INSTALLED);
            }
        } catch (IllegalStateException unused2) {
            throw new TwintMethodCalledBeforeOnCreateException();
        }
    }

    public final void d(String code) throws TwintCodeEmptyOrBlankException, TwintMethodCalledBeforeOnCreateException, TwintResultPendingException {
        s.i(code, "code");
        b(code, "ch.twint.action.TWINT_PAYMENT");
    }

    public final void e(String code) throws TwintCodeEmptyOrBlankException, TwintMethodCalledBeforeOnCreateException, TwintResultPendingException {
        s.i(code, "code");
        b(code, "ch.twint.action.TWINT_UOF_REGISTRATION");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Fragment fragment, l<? super d, j0> handler) {
        s.i(fragment, "fragment");
        s.i(handler, "handler");
        SavedStateRegistry savedStateRegistry = fragment.getSavedStateRegistry();
        s.h(savedStateRegistry, "<get-savedStateRegistry>(...)");
        this(fragment, savedStateRegistry, handler);
    }
}
