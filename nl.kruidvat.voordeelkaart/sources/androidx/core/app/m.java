package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: NotificationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f6330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f6331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v[] f6332c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final v[] f6333d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f6334e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f6335f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f6336g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f6337h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Deprecated
        public int f6338i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CharSequence f6339j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public PendingIntent f6340k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f6341l;

        /* JADX INFO: renamed from: androidx.core.app.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NotificationCompat.java */
        public static final class C0068a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final IconCompat f6342a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final CharSequence f6343b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final PendingIntent f6344c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f6345d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final Bundle f6346e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private ArrayList<v> f6347f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f6348g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f6349h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f6350i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f6351j;

            public C0068a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            private void b() {
                if (this.f6350i && this.f6344c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            public a a() {
                b();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<v> arrayList3 = this.f6347f;
                if (arrayList3 != null) {
                    for (v vVar : arrayList3) {
                        if (vVar.j()) {
                            arrayList.add(vVar);
                        } else {
                            arrayList2.add(vVar);
                        }
                    }
                }
                return new a(this.f6342a, this.f6343b, this.f6344c, this.f6346e, arrayList2.isEmpty() ? null : (v[]) arrayList2.toArray(new v[arrayList2.size()]), arrayList.isEmpty() ? null : (v[]) arrayList.toArray(new v[arrayList.size()]), this.f6345d, this.f6348g, this.f6349h, this.f6350i, this.f6351j);
            }

            private C0068a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, v[] vVarArr, boolean z11, int i11, boolean z12, boolean z13, boolean z14) {
                this.f6345d = true;
                this.f6349h = true;
                this.f6342a = iconCompat;
                this.f6343b = e.d(charSequence);
                this.f6344c = pendingIntent;
                this.f6346e = bundle;
                this.f6347f = vVarArr == null ? null : new ArrayList<>(Arrays.asList(vVarArr));
                this.f6345d = z11;
                this.f6348g = i11;
                this.f6349h = z12;
                this.f6350i = z13;
                this.f6351j = z14;
            }
        }

        public a(int i11, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i11 != 0 ? IconCompat.d(null, "", i11) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.f6340k;
        }

        public boolean b() {
            return this.f6334e;
        }

        public Bundle c() {
            return this.f6330a;
        }

        public IconCompat d() {
            int i11;
            if (this.f6331b == null && (i11 = this.f6338i) != 0) {
                this.f6331b = IconCompat.d(null, "", i11);
            }
            return this.f6331b;
        }

        public v[] e() {
            return this.f6332c;
        }

        public int f() {
            return this.f6336g;
        }

        public boolean g() {
            return this.f6335f;
        }

        public CharSequence h() {
            return this.f6339j;
        }

        public boolean i() {
            return this.f6341l;
        }

        public boolean j() {
            return this.f6337h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, v[] vVarArr, v[] vVarArr2, boolean z11, int i11, boolean z12, boolean z13, boolean z14) {
            this.f6335f = true;
            this.f6331b = iconCompat;
            if (iconCompat != null && iconCompat.h() == 2) {
                this.f6338i = iconCompat.f();
            }
            this.f6339j = e.d(charSequence);
            this.f6340k = pendingIntent;
            this.f6330a = bundle == null ? new Bundle() : bundle;
            this.f6332c = vVarArr;
            this.f6333d = vVarArr2;
            this.f6334e = z11;
            this.f6336g = i11;
            this.f6335f = z12;
            this.f6337h = z13;
            this.f6341l = z14;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class b extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private IconCompat f6352e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private IconCompat f6353f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f6354g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f6355h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f6356i;

        /* JADX INFO: compiled from: NotificationCompat.java */
        private static class a {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* JADX INFO: renamed from: androidx.core.app.m$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NotificationCompat.java */
        private static class C0069b {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            static void c(Notification.BigPictureStyle bigPictureStyle, boolean z11) {
                bigPictureStyle.showBigPictureWhenCollapsed(z11);
            }
        }

        @Override // androidx.core.app.m.g
        public void b(l lVar) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(lVar.a()).setBigContentTitle(this.f6395b);
            IconCompat iconCompat = this.f6352e;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    C0069b.a(bigContentTitle, this.f6352e.o(lVar instanceof n ? ((n) lVar).f() : null));
                } else if (iconCompat.h() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f6352e.e());
                }
            }
            if (this.f6354g) {
                if (this.f6353f == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    a.a(bigContentTitle, this.f6353f.o(lVar instanceof n ? ((n) lVar).f() : null));
                }
            }
            if (this.f6397d) {
                bigContentTitle.setSummaryText(this.f6396c);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                C0069b.c(bigContentTitle, this.f6356i);
                C0069b.b(bigContentTitle, this.f6355h);
            }
        }

        @Override // androidx.core.app.m.g
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        public b h(Bitmap bitmap) {
            this.f6353f = bitmap == null ? null : IconCompat.b(bitmap);
            this.f6354g = true;
            return this;
        }

        public b i(Bitmap bitmap) {
            this.f6352e = bitmap == null ? null : IconCompat.b(bitmap);
            return this;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class c extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence f6357e;

        @Override // androidx.core.app.m.g
        public void a(Bundle bundle) {
            super.a(bundle);
        }

        @Override // androidx.core.app.m.g
        public void b(l lVar) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(lVar.a()).setBigContentTitle(this.f6395b).bigText(this.f6357e);
            if (this.f6397d) {
                bigTextStyleBigText.setSummaryText(this.f6396c);
            }
        }

        @Override // androidx.core.app.m.g
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        public c h(CharSequence charSequence) {
            this.f6357e = e.d(charSequence);
            return this;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static final class d {
        public static Notification.BubbleMetadata a(d dVar) {
            return null;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static abstract class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected e f6394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        CharSequence f6395b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f6396c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f6397d = false;

        public void a(Bundle bundle) {
            if (this.f6397d) {
                bundle.putCharSequence("android.summaryText", this.f6396c);
            }
            CharSequence charSequence = this.f6395b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strC = c();
            if (strC != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strC);
            }
        }

        public abstract void b(l lVar);

        protected abstract String c();

        public RemoteViews d(l lVar) {
            return null;
        }

        public RemoteViews e(l lVar) {
            return null;
        }

        public RemoteViews f(l lVar) {
            return null;
        }

        public void g(e eVar) {
            if (this.f6394a != eVar) {
                this.f6394a = eVar;
                if (eVar != null) {
                    eVar.v(this);
                }
            }
        }
    }

    @Deprecated
    public static Bundle a(Notification notification) {
        return notification.extras;
    }

    public static Bitmap b(Context context, Bitmap bitmap) {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(a7.c.f913b);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(a7.c.f912a);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class e {
        boolean A;
        boolean B;
        boolean C;
        String D;
        Bundle E;
        int F;
        int G;
        Notification H;
        RemoteViews I;
        RemoteViews J;
        RemoteViews K;
        String L;
        int M;
        String N;
        long O;
        int P;
        int Q;
        boolean R;
        Notification S;
        boolean T;
        Object U;

        @Deprecated
        public ArrayList<String> V;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f6358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<a> f6359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList<t> f6360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ArrayList<a> f6361d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f6362e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        CharSequence f6363f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        String f6364g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PendingIntent f6365h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        PendingIntent f6366i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        RemoteViews f6367j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        IconCompat f6368k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        CharSequence f6369l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f6370m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f6371n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f6372o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f6373p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        g f6374q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        CharSequence f6375r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        CharSequence f6376s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        CharSequence[] f6377t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f6378u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f6379v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f6380w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        String f6381x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        boolean f6382y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        String f6383z;

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class a {
            static AudioAttributes a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            static AudioAttributes.Builder b() {
                return new AudioAttributes.Builder();
            }

            static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i11) {
                return builder.setContentType(i11);
            }

            static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i11) {
                return builder.setUsage(i11);
            }
        }

        public e(Context context, String str) {
            this.f6359b = new ArrayList<>();
            this.f6360c = new ArrayList<>();
            this.f6361d = new ArrayList<>();
            this.f6372o = true;
            this.A = false;
            this.F = 0;
            this.G = 0;
            this.M = 0;
            this.P = 0;
            this.Q = 0;
            Notification notification = new Notification();
            this.S = notification;
            this.f6358a = context;
            this.L = str;
            notification.when = System.currentTimeMillis();
            this.S.audioStreamType = -1;
            this.f6371n = 0;
            this.V = new ArrayList<>();
            this.R = true;
        }

        protected static CharSequence d(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private void m(int i11, boolean z11) {
            if (z11) {
                Notification notification = this.S;
                notification.flags = i11 | notification.flags;
            } else {
                Notification notification2 = this.S;
                notification2.flags = (~i11) & notification2.flags;
            }
        }

        public e a(int i11, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f6359b.add(new a(i11, charSequence, pendingIntent));
            return this;
        }

        public Notification b() {
            return new n(this).c();
        }

        public Bundle c() {
            if (this.E == null) {
                this.E = new Bundle();
            }
            return this.E;
        }

        public e e(boolean z11) {
            m(16, z11);
            return this;
        }

        public e f(String str) {
            this.L = str;
            return this;
        }

        public e g(int i11) {
            this.F = i11;
            return this;
        }

        public e h(PendingIntent pendingIntent) {
            this.f6365h = pendingIntent;
            return this;
        }

        public e i(CharSequence charSequence) {
            this.f6363f = d(charSequence);
            return this;
        }

        public e j(CharSequence charSequence) {
            this.f6362e = d(charSequence);
            return this;
        }

        public e k(int i11) {
            Notification notification = this.S;
            notification.defaults = i11;
            if ((i11 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e l(PendingIntent pendingIntent) {
            this.S.deleteIntent = pendingIntent;
            return this;
        }

        public e n(Bitmap bitmap) {
            this.f6368k = bitmap == null ? null : IconCompat.b(m.b(this.f6358a, bitmap));
            return this;
        }

        public e o(int i11, int i12, int i13) {
            Notification notification = this.S;
            notification.ledARGB = i11;
            notification.ledOnMS = i12;
            notification.ledOffMS = i13;
            notification.flags = ((i12 == 0 || i13 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public e p(boolean z11) {
            this.A = z11;
            return this;
        }

        public e q(int i11) {
            this.f6370m = i11;
            return this;
        }

        public e r(int i11) {
            this.f6371n = i11;
            return this;
        }

        public e s(boolean z11) {
            this.f6372o = z11;
            return this;
        }

        public e t(int i11) {
            this.S.icon = i11;
            return this;
        }

        public e u(Uri uri) {
            Notification notification = this.S;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder builderD = a.d(a.c(a.b(), 4), 5);
            this.S.audioAttributes = a.a(builderD);
            return this;
        }

        public e v(g gVar) {
            if (this.f6374q != gVar) {
                this.f6374q = gVar;
                if (gVar != null) {
                    gVar.g(this);
                }
            }
            return this;
        }

        public e w(CharSequence charSequence) {
            this.S.tickerText = d(charSequence);
            return this;
        }

        public e x(long[] jArr) {
            this.S.vibrate = jArr;
            return this;
        }

        public e y(int i11) {
            this.G = i11;
            return this;
        }

        public e z(long j11) {
            this.S.when = j11;
            return this;
        }

        @Deprecated
        public e(Context context) {
            this(context, null);
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class f extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6384e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private t f6385f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private PendingIntent f6386g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private PendingIntent f6387h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private PendingIntent f6388i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f6389j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Integer f6390k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Integer f6391l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private IconCompat f6392m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private CharSequence f6393n;

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class a {
            static Notification.Builder a(Notification.Builder builder, String str) {
                return builder.addPerson(str);
            }

            static Notification.Builder b(Notification.Builder builder, String str) {
                return builder.setCategory(str);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class c {
            static Notification.Builder a(Notification.Builder builder, Person person) {
                return builder.addPerson(person);
            }

            static Parcelable b(Person person) {
                return person;
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class d {
            static Notification.CallStyle a(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forIncomingCall(person, pendingIntent, pendingIntent2);
            }

            static Notification.CallStyle b(Person person, PendingIntent pendingIntent) {
                return Notification.CallStyle.forOngoingCall(person, pendingIntent);
            }

            static Notification.CallStyle c(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forScreeningCall(person, pendingIntent, pendingIntent2);
            }

            static Notification.CallStyle d(Notification.CallStyle callStyle, int i11) {
                return callStyle.setAnswerButtonColorHint(i11);
            }

            static Notification.CallStyle e(Notification.CallStyle callStyle, int i11) {
                return callStyle.setDeclineButtonColorHint(i11);
            }

            static Notification.CallStyle f(Notification.CallStyle callStyle, boolean z11) {
                return callStyle.setIsVideo(z11);
            }

            static Notification.CallStyle g(Notification.CallStyle callStyle, Icon icon) {
                return callStyle.setVerificationIcon(icon);
            }

            static Notification.CallStyle h(Notification.CallStyle callStyle, CharSequence charSequence) {
                return callStyle.setVerificationText(charSequence);
            }
        }

        private String i() {
            int i11 = this.f6384e;
            if (i11 == 1) {
                return this.f6394a.f6358a.getResources().getString(a7.f.f947e);
            }
            if (i11 == 2) {
                return this.f6394a.f6358a.getResources().getString(a7.f.f948f);
            }
            if (i11 != 3) {
                return null;
            }
            return this.f6394a.f6358a.getResources().getString(a7.f.f949g);
        }

        private boolean j(a aVar) {
            return aVar != null && aVar.c().getBoolean("key_action_priority");
        }

        private a k(int i11, int i12, Integer num, int i13, PendingIntent pendingIntent) {
            if (num == null) {
                num = Integer.valueOf(b7.a.d(this.f6394a.f6358a, i13));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.f6394a.f6358a.getResources().getString(i12));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
            a aVarA = new a.C0068a(IconCompat.c(this.f6394a.f6358a, i11), spannableStringBuilder, pendingIntent).a();
            aVarA.c().putBoolean("key_action_priority", true);
            return aVarA;
        }

        private a l() {
            int i11 = a7.d.f915b;
            int i12 = a7.d.f914a;
            PendingIntent pendingIntent = this.f6386g;
            if (pendingIntent == null) {
                return null;
            }
            boolean z11 = this.f6389j;
            return k(z11 ? i11 : i12, z11 ? a7.f.f944b : a7.f.f943a, this.f6390k, a7.b.f910a, pendingIntent);
        }

        private a m() {
            int i11 = a7.d.f916c;
            PendingIntent pendingIntent = this.f6387h;
            return pendingIntent == null ? k(i11, a7.f.f946d, this.f6391l, a7.b.f911b, this.f6388i) : k(i11, a7.f.f945c, this.f6391l, a7.b.f911b, pendingIntent);
        }

        @Override // androidx.core.app.m.g
        public void a(Bundle bundle) {
            super.a(bundle);
            bundle.putInt("android.callType", this.f6384e);
            bundle.putBoolean("android.callIsVideo", this.f6389j);
            t tVar = this.f6385f;
            if (tVar != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("android.callPerson", c.b(tVar.h()));
                } else {
                    bundle.putParcelable("android.callPersonCompat", tVar.i());
                }
            }
            IconCompat iconCompat = this.f6392m;
            if (iconCompat != null) {
                bundle.putParcelable("android.verificationIcon", b.a(iconCompat.o(this.f6394a.f6358a)));
            }
            bundle.putCharSequence("android.verificationText", this.f6393n);
            bundle.putParcelable("android.answerIntent", this.f6386g);
            bundle.putParcelable("android.declineIntent", this.f6387h);
            bundle.putParcelable("android.hangUpIntent", this.f6388i);
            Integer num = this.f6390k;
            if (num != null) {
                bundle.putInt("android.answerColor", num.intValue());
            }
            Integer num2 = this.f6391l;
            if (num2 != null) {
                bundle.putInt("android.declineColor", num2.intValue());
            }
        }

        @Override // androidx.core.app.m.g
        public void b(l lVar) {
            int i11 = Build.VERSION.SDK_INT;
            CharSequence charSequenceI = null;
            callStyleA = null;
            Notification.CallStyle callStyleA = null;
            charSequenceI = null;
            if (i11 < 31) {
                Notification.Builder builderA = lVar.a();
                t tVar = this.f6385f;
                builderA.setContentTitle(tVar != null ? tVar.c() : null);
                Bundle bundle = this.f6394a.E;
                if (bundle != null && bundle.containsKey("android.text")) {
                    charSequenceI = this.f6394a.E.getCharSequence("android.text");
                }
                if (charSequenceI == null) {
                    charSequenceI = i();
                }
                builderA.setContentText(charSequenceI);
                t tVar2 = this.f6385f;
                if (tVar2 != null) {
                    if (tVar2.a() != null) {
                        b.b(builderA, this.f6385f.a().o(this.f6394a.f6358a));
                    }
                    if (i11 >= 28) {
                        c.a(builderA, this.f6385f.h());
                    } else {
                        a.a(builderA, this.f6385f.d());
                    }
                }
                a.b(builderA, "call");
                return;
            }
            int i12 = this.f6384e;
            if (i12 == 1) {
                callStyleA = d.a(this.f6385f.h(), this.f6387h, this.f6386g);
            } else if (i12 == 2) {
                callStyleA = d.b(this.f6385f.h(), this.f6388i);
            } else if (i12 == 3) {
                callStyleA = d.c(this.f6385f.h(), this.f6388i, this.f6386g);
            } else if (Log.isLoggable("NotifCompat", 3)) {
                Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + String.valueOf(this.f6384e));
            }
            if (callStyleA != null) {
                callStyleA.setBuilder(lVar.a());
                Integer num = this.f6390k;
                if (num != null) {
                    d.d(callStyleA, num.intValue());
                }
                Integer num2 = this.f6391l;
                if (num2 != null) {
                    d.e(callStyleA, num2.intValue());
                }
                d.h(callStyleA, this.f6393n);
                IconCompat iconCompat = this.f6392m;
                if (iconCompat != null) {
                    d.g(callStyleA, iconCompat.o(this.f6394a.f6358a));
                }
                d.f(callStyleA, this.f6389j);
            }
        }

        @Override // androidx.core.app.m.g
        protected String c() {
            return "androidx.core.app.NotificationCompat$CallStyle";
        }

        public ArrayList<a> h() {
            a aVarM = m();
            a aVarL = l();
            ArrayList<a> arrayList = new ArrayList<>(3);
            arrayList.add(aVarM);
            ArrayList<a> arrayList2 = this.f6394a.f6359b;
            int i11 = 2;
            if (arrayList2 != null) {
                for (a aVar : arrayList2) {
                    if (aVar.j()) {
                        arrayList.add(aVar);
                    } else if (!j(aVar)) {
                        arrayList.add(aVar);
                        i11--;
                    }
                    if (aVarL != null && i11 == 1) {
                        arrayList.add(aVarL);
                        i11--;
                    }
                }
            }
            if (aVarL != null && i11 >= 1) {
                arrayList.add(aVarL);
            }
            return arrayList;
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        static class b {
            static void b(Notification.Builder builder, Icon icon) {
                builder.setLargeIcon(icon);
            }

            static Parcelable a(Icon icon) {
                return icon;
            }
        }
    }
}
