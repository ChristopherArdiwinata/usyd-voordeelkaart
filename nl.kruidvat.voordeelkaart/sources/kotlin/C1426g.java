package kotlin;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.widget.Toast;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import h70.u;
import i70.g;
import i70.i;
import kotlin.C1426g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.p;

/* JADX INFO: renamed from: ca0.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContextExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\t\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\r\u001a\u00020\u0004*\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a1\u0010\u0012\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010\u0014\u001a\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroid/content/Context;", "Landroid/app/Activity;", "b", "(Landroid/content/Context;)Landroid/app/Activity;", "Ll30/j0;", "d", "(Landroid/content/Context;)Ll30/j0;", "", "phoneNumber", "f", "(Landroid/content/Context;Ljava/lang/String;)Ll30/j0;", OTUXParamsKeys.OT_UX_TITLE, "text", "e", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "label", "Lkotlin/Function0;", "onTextCopied", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lz30/a;)V", "context", "Li70/g;", "c", "(Landroid/content/Context;)Li70/g;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1426g {

    /* JADX INFO: renamed from: ca0.g$a */
    /* JADX INFO: compiled from: ContextExt.kt */
    @f(c = "nl.kruidvat.customer.app.ext.ContextExtKt$getLocaleChangedFlow$1", f = "ContextExt.kt", l = {173}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/u;", "Ll30/j0;", "<anonymous>", "(Lh70/u;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<u<? super j0>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f12569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12570b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f12571c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f12572d;

        /* JADX INFO: renamed from: ca0.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ContextExt.kt */
        @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"ca0/g$a$a", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Ll30/j0;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0196a extends BroadcastReceiver {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ u<j0> f12573a;

            /* JADX WARN: Multi-variable type inference failed */
            C0196a(u<? super j0> uVar) {
                this.f12573a = uVar;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                s.i(intent, "intent");
                if (s.e(intent.getAction(), "android.intent.action.LOCALE_CHANGED")) {
                    this.f12573a.a(j0.f45804a);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f12572d = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 l(Context context, C0196a c0196a) {
            context.unregisterReceiver(c0196a);
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f12572d, continuation);
            aVar.f12571c = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(u<? super j0> uVar, Continuation<? super j0> continuation) {
            return ((a) create(uVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            u uVar = (u) this.f12571c;
            Object objF = b.f();
            int i11 = this.f12570b;
            if (i11 == 0) {
                v.b(obj);
                final C0196a c0196a = new C0196a(uVar);
                this.f12572d.registerReceiver(c0196a, new IntentFilter("android.intent.action.LOCALE_CHANGED"));
                final Context context = this.f12572d;
                z30.a aVar = new z30.a() { // from class: ca0.f
                    @Override // z30.a
                    public final Object invoke() {
                        return C1426g.a.l(context, c0196a);
                    }
                };
                this.f12571c = l.a(uVar);
                this.f12569a = l.a(c0196a);
                this.f12570b = 1;
                if (h70.s.b(uVar, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    public static final void a(Context context, String label, String text, z30.a<j0> onTextCopied) {
        s.i(context, "<this>");
        s.i(label, "label");
        s.i(text, "text");
        s.i(onTextCopied, "onTextCopied");
        ClipboardManager clipboardManager = (ClipboardManager) b7.a.k(context, ClipboardManager.class);
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(label, text));
        }
        if (Build.VERSION.SDK_INT <= 32) {
            Toast.makeText(context, context.getString(nl.kruidvat.voordeelkaart.R.string.clipboard_text_copied), 0).show();
        }
        onTextCopied.invoke();
    }

    public static final Activity b(Context context) {
        s.i(context, "<this>");
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        s.h(baseContext, "getBaseContext(...)");
        return b(baseContext);
    }

    public static final g<j0> c(Context context) {
        s.i(context, "context");
        return i.e(new a(context, null));
    }

    public static final j0 d(Context context) {
        if (context == null) {
            return null;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        context.startActivity(intent);
        return j0.f45804a;
    }

    public static final void e(Context context, String str, String str2) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        if (str != null) {
            intent.putExtra("android.intent.extra.SUBJECT", str);
        }
        if (str2 != null) {
            intent.putExtra("android.intent.extra.TEXT", str2);
        }
        if (context != null) {
            if (str == null) {
                str = "";
            }
            context.startActivity(Intent.createChooser(intent, str));
        }
    }

    public static final j0 f(Context context, String phoneNumber) {
        s.i(phoneNumber, "phoneNumber");
        if (context == null) {
            return null;
        }
        context.startActivity(new Intent("android.intent.action.DIAL", Uri.parse("tel:" + phoneNumber)));
        return j0.f45804a;
    }
}
