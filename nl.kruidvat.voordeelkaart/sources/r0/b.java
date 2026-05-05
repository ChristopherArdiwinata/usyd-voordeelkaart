package r0;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import r0.a;

/* JADX INFO: compiled from: CustomTabsIntent.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f64258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f64259b;

    /* JADX INFO: compiled from: CustomTabsIntent.java */
    private static class a {
        static ActivityOptions a() {
            return ActivityOptions.makeBasic();
        }
    }

    /* JADX INFO: renamed from: r0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CustomTabsIntent.java */
    private static class C0997b {
        static String a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: CustomTabsIntent.java */
    private static class c {
        static void a(ActivityOptions activityOptions, boolean z11) {
            activityOptions.setShareIdentityEnabled(z11);
        }
    }

    /* JADX INFO: compiled from: CustomTabsIntent.java */
    private static class d {
        static void a(ActivityOptions activityOptions, boolean z11) {
            activityOptions.setAllowPassThroughOnTouchOutside(z11);
        }
    }

    /* JADX INFO: compiled from: CustomTabsIntent.java */
    public static final class e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ArrayList<Bundle> f64262c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ActivityOptions f64263d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ArrayList<Bundle> f64264e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private SparseArray<Bundle> f64265f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f64266g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f64269j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private ArrayList<Bundle> f64270k;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Intent f64260a = new Intent("android.intent.action.VIEW");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a.C0996a f64261b = new a.C0996a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f64267h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f64268i = true;

        private void b() {
            if (this.f64263d == null) {
                this.f64263d = a.a();
            }
            d.a(this.f64263d, b.a(this.f64260a));
        }

        private void c() {
            String strA = C0997b.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            Bundle bundleExtra = this.f64260a.hasExtra("com.android.browser.headers") ? this.f64260a.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (bundleExtra.containsKey("Accept-Language")) {
                return;
            }
            bundleExtra.putString("Accept-Language", strA);
            this.f64260a.putExtra("com.android.browser.headers", bundleExtra);
        }

        private void e(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f64260a.putExtras(bundle);
        }

        private void f() {
            if (this.f64263d == null) {
                this.f64263d = a.a();
            }
            c.a(this.f64263d, this.f64269j);
        }

        public b a() {
            if (!this.f64260a.hasExtra("android.support.customtabs.extra.SESSION")) {
                e(null, null);
            }
            ArrayList<Bundle> arrayList = this.f64262c;
            if (arrayList != null) {
                this.f64260a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<Bundle> arrayList2 = this.f64264e;
            if (arrayList2 != null) {
                this.f64260a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f64260a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f64268i);
            this.f64260a.putExtras(this.f64261b.a().a());
            Bundle bundle = this.f64266g;
            if (bundle != null) {
                this.f64260a.putExtras(bundle);
            }
            if (this.f64265f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f64265f);
                this.f64260a.putExtras(bundle2);
            }
            this.f64260a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f64267h);
            ArrayList<Bundle> arrayList3 = this.f64270k;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                this.f64260a.putParcelableArrayListExtra("androidx.browser.customtabs.extra.CUSTOM_CONTENT_ACTIONS", this.f64270k);
            }
            int i11 = Build.VERSION.SDK_INT;
            c();
            if (i11 >= 34) {
                f();
            }
            if (i11 >= 36) {
                b();
            }
            ActivityOptions activityOptions = this.f64263d;
            return new b(this.f64260a, activityOptions != null ? activityOptions.toBundle() : null);
        }

        public e d(r0.a aVar) {
            this.f64266g = aVar.a();
            return this;
        }

        public e g(boolean z11) {
            this.f64260a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", z11 ? 1 : 0);
            return this;
        }
    }

    b(Intent intent, Bundle bundle) {
        this.f64258a = intent;
        this.f64259b = bundle;
    }

    public static boolean a(Intent intent) {
        return !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false);
    }

    public void b(Context context, Uri uri) {
        this.f64258a.setData(uri);
        b7.a.p(context, this.f64258a, this.f64259b);
    }
}
