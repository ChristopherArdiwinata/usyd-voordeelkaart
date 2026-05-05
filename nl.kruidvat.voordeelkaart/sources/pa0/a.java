package pa0;

import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.view.C1418y;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.app.versioning.VersionChecker;
import com.ovolab.asw.consumer2.app.versioning.VersionCheckerExtKt;
import f70.e1;
import f70.k;
import f70.o0;
import i70.i;
import i70.p0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import nl.kruidvat.customer.app.core.KVApp;
import z30.p;

/* JADX INFO: compiled from: BaseActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0017\u0018\u0000 $2\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0013\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010!\u001a\u00020\u001c8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001e¨\u0006%"}, d2 = {"Lpa0/a;", "Landroidx/appcompat/app/c;", "<init>", "()V", "", "tag", "message", "Ll30/j0;", "G", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "E", "onStop", "", OTUXParamsKeys.OT_UX_TITLE, "setTitle", "(Ljava/lang/CharSequence;)V", "", "titleId", "(I)V", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "titleView", "", "b", "Z", "F", "()Z", "autoCheckVersion", "c", "autoCheckVersionShownOnce", "d", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class a extends androidx.appcompat.app.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f61144e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private TextView titleView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean autoCheckVersion = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean autoCheckVersionShownOnce;

    /* JADX INFO: compiled from: BaseActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"pa0/a$b", "Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker$Events;", "", "mandatory", "Ll30/j0;", "onAlertShown", "(Z)V", "onContinue", "()V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends VersionChecker.Events {
        b() {
        }

        @Override // com.ovolab.asw.consumer2.app.versioning.VersionChecker.Events
        public void onAlertShown(boolean mandatory) {
            super.onAlertShown(mandatory);
            a.this.autoCheckVersionShownOnce = true;
        }

        @Override // com.ovolab.asw.consumer2.app.versioning.VersionChecker.Events
        public void onContinue() {
            super.onContinue();
            a.this.autoCheckVersionShownOnce = false;
        }
    }

    /* JADX INFO: compiled from: BaseActivity.kt */
    @f(c = "nl.kruidvat.customer.app.ui.BaseActivity$onCreate$2", f = "BaseActivity.kt", l = {R.styleable.AppCompatTheme_listPreferredItemHeightSmall}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61149a;

        /* JADX INFO: renamed from: pa0.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BaseActivity.kt */
        @f(c = "nl.kruidvat.customer.app.ui.BaseActivity$onCreate$2$1", f = "BaseActivity.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "isLocked", "Ll30/j0;", "<anonymous>", "(Z)V"}, k = 3, mv = {2, 2, 0})
        static final class C0940a extends m implements p<Boolean, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f61151a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ boolean f61152b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f61153c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0940a(a aVar, Continuation<? super C0940a> continuation) {
                super(2, continuation);
                this.f61153c = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                C0940a c0940a = new C0940a(this.f61153c, continuation);
                c0940a.f61152b = ((Boolean) obj).booleanValue();
                return c0940a;
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super j0> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                boolean z11 = this.f61152b;
                q30.b.f();
                if (this.f61151a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                try {
                    this.f61153c.setRequestedOrientation(z11 ? 1 : 4);
                } catch (Exception unused) {
                }
                return j0.f45804a;
            }

            public final Object invoke(boolean z11, Continuation<? super j0> continuation) {
                return ((C0940a) create(Boolean.valueOf(z11), continuation)).invokeSuspend(j0.f45804a);
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f61149a;
            if (i11 == 0) {
                v.b(obj);
                p0<Boolean> p0VarP = KVApp.INSTANCE.get().P();
                C0940a c0940a = new C0940a(a.this, null);
                this.f61149a = 1;
                if (i.j(p0VarP, c0940a, this) == objF) {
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

    public final void E() {
        if (!getAutoCheckVersion() || this.autoCheckVersionShownOnce) {
            return;
        }
        VersionCheckerExtKt.checkAppVersion((Context) this, (VersionChecker.Events) new b(), true);
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public boolean getAutoCheckVersion() {
        return this.autoCheckVersion;
    }

    public final void G(String tag, String message) {
        s.i(tag, "tag");
        s.i(message, "message");
    }

    @Override // androidx.fragment.app.u, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.M(1);
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        if (extras != null && extras.containsKey("title_key")) {
            if (extras.get("title_key") instanceof String) {
                setTitle(extras.getString("title_key"));
            } else if (extras.get("title_key") instanceof Integer) {
                setTitle(extras.getInt("title_key"));
            }
        }
        k.d(C1418y.a(this), e1.c(), null, new c(null), 2, null);
    }

    @Override // androidx.fragment.app.u, android.app.Activity
    protected void onResume() {
        super.onResume();
        KVApp.INSTANCE.c().R(false);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.u, android.app.Activity
    protected void onStop() {
        super.onStop();
        if (this.autoCheckVersionShownOnce) {
            VersionChecker versionChecker = VersionCheckerExtKt.getVersionChecker(this);
            if (versionChecker == null || !versionChecker.getVisibleAlert()) {
                this.autoCheckVersionShownOnce = false;
            }
        }
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence title) {
        TextView textView = this.titleView;
        if (textView == null) {
            super.setTitle(title);
        } else if (textView != null) {
            textView.setText(title);
        }
    }

    @Override // android.app.Activity
    public void setTitle(int titleId) {
        TextView textView = this.titleView;
        if (textView == null) {
            super.setTitle(titleId);
        } else if (textView != null) {
            textView.setText(titleId);
        }
    }
}
