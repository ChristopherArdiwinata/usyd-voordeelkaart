package g8;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.StrictMode;
import androidx.glance.appwidget.action.ActionTrampolineActivity;
import androidx.glance.appwidget.action.InvisibleActionTrampolineActivity;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.TranslationContext;
import kotlin.jvm.internal.u;
import l30.j0;

/* JADX INFO: compiled from: ActionTrampoline.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a1\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0017\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroid/content/Intent;", "Lf8/m1;", "translationContext", "", "viewId", "Lg8/c;", "type", "Landroid/os/Bundle;", "activityOptions", "b", "(Landroid/content/Intent;Lf8/m1;ILg8/c;Landroid/os/Bundle;)Landroid/content/Intent;", "", "extraData", "Landroid/net/Uri;", "d", "(Lf8/m1;ILg8/c;Ljava/lang/String;)Landroid/net/Uri;", "Landroid/app/Activity;", "intent", "Ll30/j0;", "f", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Lkotlin/Function0;", "block", "a", "(Lz30/a;)V", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: compiled from: ActionTrampoline.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 8, 0})
    static final class a extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f31479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f31480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Intent f31481d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Bundle f31482e;

        /* JADX INFO: renamed from: g8.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ActionTrampoline.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public /* synthetic */ class C0436a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f31483a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.ACTIVITY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.BROADCAST.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[c.CALLBACK.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[c.SERVICE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[c.FOREGROUND_SERVICE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f31483a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Activity activity, Intent intent, Bundle bundle) {
            super(0);
            this.f31479b = str;
            this.f31480c = activity;
            this.f31481d = intent;
            this.f31482e = bundle;
        }

        public final void a() {
            int i11 = C0436a.f31483a[c.valueOf(this.f31479b).ordinal()];
            if (i11 == 1) {
                this.f31480c.startActivity(this.f31481d, this.f31482e);
                return;
            }
            if (i11 == 2 || i11 == 3) {
                this.f31480c.sendBroadcast(this.f31481d);
                return;
            }
            if (i11 == 4) {
                this.f31480c.startService(this.f31481d);
            } else {
                if (i11 != 5) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    f.f31485a.a(this.f31480c, this.f31481d);
                } else {
                    this.f31480c.startService(this.f31481d);
                }
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    public static final void a(z30.a<j0> aVar) {
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy(Build.VERSION.SDK_INT >= 31 ? q.f31486a.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build() : new StrictMode.VmPolicy.Builder().build());
        aVar.invoke();
        StrictMode.setVmPolicy(vmPolicy);
    }

    public static final Intent b(Intent intent, TranslationContext translationContext, int i11, c cVar, Bundle bundle) {
        Intent intent2 = new Intent(translationContext.getContext(), (Class<?>) (cVar == c.ACTIVITY ? ActionTrampolineActivity.class : InvisibleActionTrampolineActivity.class));
        intent2.setData(e(translationContext, i11, cVar, null, 8, null));
        intent2.putExtra("ACTION_TYPE", cVar.name());
        intent2.putExtra("ACTION_INTENT", intent);
        if (bundle != null) {
            intent2.putExtra("ACTIVITY_OPTIONS", bundle);
        }
        return intent2;
    }

    public static /* synthetic */ Intent c(Intent intent, TranslationContext translationContext, int i11, c cVar, Bundle bundle, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            bundle = null;
        }
        return b(intent, translationContext, i11, cVar, bundle);
    }

    public static final Uri d(TranslationContext translationContext, int i11, c cVar, String str) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("glance-action");
        builder.path(cVar.name());
        builder.appendQueryParameter("appWidgetId", String.valueOf(translationContext.getAppWidgetId()));
        builder.appendQueryParameter("viewId", String.valueOf(i11));
        builder.appendQueryParameter("viewSize", l6.l.l(translationContext.getLayoutSize()));
        builder.appendQueryParameter("extraData", str);
        if (translationContext.getIsLazyCollectionDescendant()) {
            builder.appendQueryParameter("lazyCollection", String.valueOf(translationContext.getLayoutCollectionViewId()));
            builder.appendQueryParameter("lazeViewItem", String.valueOf(translationContext.getLayoutCollectionItemId()));
        }
        return builder.build();
    }

    public static /* synthetic */ Uri e(TranslationContext translationContext, int i11, c cVar, String str, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            str = "";
        }
        return d(translationContext, i11, cVar, str);
    }

    public static final void f(Activity activity, Intent intent) {
        Parcelable parcelableExtra = intent.getParcelableExtra("ACTION_INTENT");
        if (parcelableExtra == null) {
            throw new IllegalArgumentException("List adapter activity trampoline invoked without specifying target intent.");
        }
        Intent intent2 = (Intent) parcelableExtra;
        if (intent.hasExtra("android.widget.extra.CHECKED")) {
            intent2.putExtra("android.widget.extra.CHECKED", intent.getBooleanExtra("android.widget.extra.CHECKED", false));
        }
        String stringExtra = intent.getStringExtra("ACTION_TYPE");
        if (stringExtra == null) {
            throw new IllegalArgumentException("List adapter activity trampoline invoked without trampoline type");
        }
        a(new a(stringExtra, activity, intent2, intent.getBundleExtra("ACTIVITY_OPTIONS")));
        activity.finish();
    }
}
