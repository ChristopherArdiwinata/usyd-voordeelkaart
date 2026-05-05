package androidx.core.widget;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Parcel;
import android.util.Base64;
import android.util.Log;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import androidx.core.widget.l;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;

/* JADX INFO: compiled from: RemoteViewsCompatService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0003\t\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Landroidx/core/widget/RemoteViewsCompatService;", "Landroid/widget/RemoteViewsService;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/widget/RemoteViewsService$RemoteViewsFactory;", "onGetViewFactory", "(Landroid/content/Intent;)Landroid/widget/RemoteViewsService$RemoteViewsFactory;", "a", "b", "c", "core-remoteviews_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class RemoteViewsCompatService extends RemoteViewsService {

    /* JADX INFO: compiled from: RemoteViewsCompatService.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Landroidx/core/widget/RemoteViewsCompatService$b;", "", "Landroid/os/Parcel;", "parcel", "<init>", "(Landroid/os/Parcel;)V", "", "a", "[B", "mItemsBytes", "", "b", "Ljava/lang/String;", "mBuildVersion", "", "c", "J", "mAppVersion", "d", "core-remoteviews_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final byte[] mItemsBytes;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final String mBuildVersion;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final long mAppVersion;

        /* JADX INFO: renamed from: androidx.core.widget.RemoteViewsCompatService$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: RemoteViewsCompatService.kt */
        @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u001a\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00152\u0006\u0010\u0016\u001a\u00020\u00072\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00028\u00000\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\u001e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00152\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00028\u00000\u0017H\u0000¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroidx/core/widget/RemoteViewsCompatService$b$a;", "", "<init>", "()V", "", "appWidgetId", "viewId", "", "c", "(II)Ljava/lang/String;", "Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", "d", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "Landroidx/core/widget/l$b;", "f", "(Landroid/content/Context;II)Landroidx/core/widget/l$b;", "", "e", "(Landroid/content/Context;)Ljava/lang/Long;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "hexString", "Lkotlin/Function1;", "Landroid/os/Parcel;", "creator", "b", "(Ljava/lang/String;Lz30/l;)Ljava/lang/Object;", "", "bytes", "a", "([BLz30/l;)Ljava/lang/Object;", "PREFS_FILENAME", "Ljava/lang/String;", "core-remoteviews_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Companion {

            /* JADX INFO: renamed from: androidx.core.widget.RemoteViewsCompatService$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RemoteViewsCompatService.kt */
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/os/Parcel;", "it", "Landroidx/core/widget/l$b;", "a", "(Landroid/os/Parcel;)Landroidx/core/widget/l$b;"}, k = 3, mv = {1, 8, 0})
            static final class C0075a extends u implements z30.l<Parcel, l.b> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static final C0075a f6727b = new C0075a();

                C0075a() {
                    super(1);
                }

                @Override // z30.l
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final l.b invoke(Parcel it) {
                    s.i(it, "it");
                    return new l.b(it);
                }
            }

            /* JADX INFO: renamed from: androidx.core.widget.RemoteViewsCompatService$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RemoteViewsCompatService.kt */
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/os/Parcel;", "it", "Landroidx/core/widget/RemoteViewsCompatService$b;", "a", "(Landroid/os/Parcel;)Landroidx/core/widget/RemoteViewsCompatService$b;"}, k = 3, mv = {1, 8, 0})
            static final class C0076b extends u implements z30.l<Parcel, b> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static final C0076b f6728b = new C0076b();

                C0076b() {
                    super(1);
                }

                @Override // z30.l
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final b invoke(Parcel it) {
                    s.i(it, "it");
                    return new b(it);
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final <P> P a(byte[] bytes, z30.l<? super Parcel, ? extends P> creator) {
                s.i(bytes, "bytes");
                s.i(creator, "creator");
                Parcel parcelObtain = Parcel.obtain();
                s.h(parcelObtain, "obtain()");
                try {
                    parcelObtain.unmarshall(bytes, 0, bytes.length);
                    parcelObtain.setDataPosition(0);
                    return creator.invoke(parcelObtain);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public final <P> P b(String hexString, z30.l<? super Parcel, ? extends P> creator) {
                s.i(hexString, "hexString");
                s.i(creator, "creator");
                byte[] bArrDecode = Base64.decode(hexString, 0);
                s.h(bArrDecode, "decode(hexString, Base64.DEFAULT)");
                return (P) a(bArrDecode, creator);
            }

            public final String c(int appWidgetId, int viewId) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(appWidgetId);
                sb2.append(':');
                sb2.append(viewId);
                return sb2.toString();
            }

            public final SharedPreferences d(Context context) {
                s.i(context, "context");
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.core.widget.prefs.RemoteViewsCompat", 0);
                s.h(sharedPreferences, "context.getSharedPrefere…S_FILENAME, MODE_PRIVATE)");
                return sharedPreferences;
            }

            public final Long e(Context context) {
                s.i(context, "context");
                try {
                    return Long.valueOf(c7.a.a(context.getPackageManager().getPackageInfo(context.getPackageName(), 0)));
                } catch (PackageManager.NameNotFoundException e11) {
                    Log.e("RemoteViewsCompatServic", "Couldn't retrieve version code for " + context.getPackageManager(), e11);
                    return null;
                }
            }

            public final l.b f(Context context, int appWidgetId, int viewId) {
                s.i(context, "context");
                String string = d(context).getString(c(appWidgetId, viewId), null);
                if (string == null) {
                    Log.w("RemoteViewsCompatServic", "No collection items were stored for widget " + appWidgetId);
                    return null;
                }
                b bVar = (b) b(string, C0076b.f6728b);
                if (!s.e(Build.VERSION.INCREMENTAL, bVar.mBuildVersion)) {
                    Log.w("RemoteViewsCompatServic", "Android version code has changed, not using stored collection items for widget " + appWidgetId);
                    return null;
                }
                Long lE = e(context);
                if (lE == null) {
                    Log.w("RemoteViewsCompatServic", "Couldn't get version code, not using stored collection items for widget " + appWidgetId);
                    return null;
                }
                if (lE.longValue() != bVar.mAppVersion) {
                    Log.w("RemoteViewsCompatServic", "App version code has changed, not using stored collection items for widget " + appWidgetId);
                    return null;
                }
                try {
                    return (l.b) a(bVar.mItemsBytes, C0075a.f6727b);
                } catch (Throwable th2) {
                    Log.e("RemoteViewsCompatServic", "Unable to deserialize stored collection items for widget " + appWidgetId, th2);
                    return null;
                }
            }

            private Companion() {
            }
        }

        public b(Parcel parcel) {
            s.i(parcel, "parcel");
            byte[] bArr = new byte[parcel.readInt()];
            this.mItemsBytes = bArr;
            parcel.readByteArray(bArr);
            String string = parcel.readString();
            s.f(string);
            this.mBuildVersion = string;
            this.mAppVersion = parcel.readLong();
        }
    }

    @Override // android.widget.RemoteViewsService
    public RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        s.i(intent, "intent");
        int intExtra = intent.getIntExtra("appWidgetId", -1);
        if (intExtra == -1) {
            throw new IllegalStateException("No app widget id was present in the intent");
        }
        int intExtra2 = intent.getIntExtra("androidx.core.widget.extra.view_id", -1);
        if (intExtra2 != -1) {
            return new c(this, intExtra, intExtra2);
        }
        throw new IllegalStateException("No view id was present in the intent");
    }

    /* JADX INFO: compiled from: RemoteViewsCompatService.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000 &2\u00020\u0001:\u0001\u0016B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0010J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010 R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Landroidx/core/widget/RemoteViewsCompatService$c;", "Landroid/widget/RemoteViewsService$RemoteViewsFactory;", "Landroid/content/Context;", "mContext", "", "mAppWidgetId", "mViewId", "<init>", "(Landroid/content/Context;II)V", "Ll30/j0;", "b", "()V", "onCreate", "onDataSetChanged", "onDestroy", "getCount", "()I", "position", "Landroid/widget/RemoteViews;", "getViewAt", "(I)Landroid/widget/RemoteViews;", "", "a", "()Ljava/lang/Void;", "getViewTypeCount", "", "getItemId", "(I)J", "", "hasStableIds", "()Z", "Landroid/content/Context;", "I", "c", "Landroidx/core/widget/l$b;", "d", "Landroidx/core/widget/l$b;", "mItems", "e", "core-remoteviews_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class c implements RemoteViewsService.RemoteViewsFactory {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final l.b f6730f = new l.b(new long[0], new RemoteViews[0], false, 1);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Context mContext;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int mAppWidgetId;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int mViewId;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private l.b mItems;

        public c(Context mContext, int i11, int i12) {
            s.i(mContext, "mContext");
            this.mContext = mContext;
            this.mAppWidgetId = i11;
            this.mViewId = i12;
            this.mItems = f6730f;
        }

        private final void b() {
            l.b bVarF = b.INSTANCE.f(this.mContext, this.mAppWidgetId, this.mViewId);
            if (bVarF == null) {
                bVarF = f6730f;
            }
            this.mItems = bVarF;
        }

        public Void a() {
            return null;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public int getCount() {
            return this.mItems.a();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public long getItemId(int position) {
            try {
                return this.mItems.b(position);
            } catch (ArrayIndexOutOfBoundsException unused) {
                return -1L;
            }
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public /* bridge */ /* synthetic */ RemoteViews getLoadingView() {
            return (RemoteViews) a();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public RemoteViews getViewAt(int position) {
            try {
                return this.mItems.c(position);
            } catch (ArrayIndexOutOfBoundsException unused) {
                return new RemoteViews(this.mContext.getPackageName(), l7.a.f46376a);
            }
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public int getViewTypeCount() {
            return this.mItems.getMViewTypeCount();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public boolean hasStableIds() {
            return this.mItems.getMHasStableIds();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public void onCreate() {
            b();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public void onDataSetChanged() {
            b();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public void onDestroy() {
        }
    }
}
