package k8;

import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.widget.RemoteViews;
import com.adyen.threeds2.R;
import d8.EmittableImage;
import d8.t;
import d8.v;
import d8.w;
import d8.z;
import kotlin.EnumC1951r0;
import kotlin.InsertedViewInfo;
import kotlin.Metadata;
import kotlin.TintAndAlphaColorFilterParams;
import kotlin.TranslationContext;
import kotlin.jvm.internal.u;
import m8.e;
import m8.q;
import v4.t1;
import z30.p;

/* JADX INFO: compiled from: ImageTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a.\u0010\u001b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Landroid/widget/RemoteViews;", "Lf8/m1;", "translationContext", "Ld8/n;", "element", "Ll30/j0;", "e", "(Landroid/widget/RemoteViews;Lf8/m1;Ld8/n;)V", "Lf8/r0;", "b", "(Ld8/n;)Lf8/r0;", "rv", "Ld8/h;", "colorFilterParams", "Lf8/k0;", "viewDef", "a", "(Lf8/m1;Landroid/widget/RemoteViews;Ld8/h;Lf8/k0;)V", "", "viewId", "Ld8/v;", "provider", "d", "(Landroid/widget/RemoteViews;ILd8/v;)V", "Lv4/r1;", "notNight", "night", "c", "(Landroid/widget/RemoteViews;IJJ)V", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class a extends u implements p<q, t.b, q> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f43437b = new a();

        public a() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final q invoke(q qVar, t.b bVar) {
            return bVar instanceof q ? bVar : qVar;
        }
    }

    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class b extends u implements p<m8.j, t.b, m8.j> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f43438b = new b();

        public b() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m8.j invoke(m8.j jVar, t.b bVar) {
            return bVar instanceof m8.j ? bVar : jVar;
        }
    }

    private static final void a(TranslationContext translationContext, RemoteViews remoteViews, d8.h hVar, InsertedViewInfo insertedViewInfo) {
        if (hVar instanceof z) {
            r8.a aVarA = ((z) hVar).a();
            if (Build.VERSION.SDK_INT >= 31) {
                e.f43436a.a(translationContext, remoteViews, aVarA, insertedViewInfo.getMainViewId());
                return;
            } else {
                androidx.core.widget.l.d(remoteViews, insertedViewInfo.getMainViewId(), t1.j(aVarA.a(translationContext.getContext())));
                return;
            }
        }
        if (!(hVar instanceof TintAndAlphaColorFilterParams)) {
            throw new IllegalArgumentException("An unsupported ColorFilter was used.");
        }
        if (Build.VERSION.SDK_INT > 30) {
            Log.e("GlanceAppWidget", "There is no use case yet to support this colorFilter in S+ versions.", new Throwable());
            return;
        }
        int iJ = t1.j(((TintAndAlphaColorFilterParams) hVar).getColorProvider().a(translationContext.getContext()));
        androidx.core.widget.l.d(remoteViews, insertedViewInfo.getMainViewId(), iJ);
        androidx.core.widget.l.g(remoteViews, insertedViewInfo.getMainViewId(), Color.alpha(iJ));
    }

    private static final EnumC1951r0 b(EmittableImage emittableImage) {
        boolean zD = w.d(emittableImage);
        int contentScale = emittableImage.getContentScale();
        e.Companion companion = m8.e.INSTANCE;
        if (m8.e.g(contentScale, companion.a())) {
            return zD ? EnumC1951r0.ImageCropDecorative : EnumC1951r0.ImageCrop;
        }
        if (m8.e.g(contentScale, companion.c())) {
            return zD ? EnumC1951r0.ImageFitDecorative : EnumC1951r0.ImageFit;
        }
        if (m8.e.g(contentScale, companion.b())) {
            return zD ? EnumC1951r0.ImageFillBoundsDecorative : EnumC1951r0.ImageFillBounds;
        }
        Log.w("GlanceAppWidget", "Unsupported ContentScale user: " + ((Object) m8.e.i(emittableImage.getContentScale())));
        return EnumC1951r0.ImageFit;
    }

    public static final void c(RemoteViews remoteViews, int i11, long j11, long j12) {
        androidx.core.widget.l.e(remoteViews, i11, t1.j(j11), t1.j(j12));
    }

    private static final void d(RemoteViews remoteViews, int i11, v vVar) {
        d.f43435a.a(remoteViews, i11, vVar.a());
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(android.widget.RemoteViews r3, kotlin.TranslationContext r4, d8.EmittableImage r5) {
        /*
            f8.r0 r0 = b(r5)
            d8.t r1 = r5.getModifier()
            f8.k0 r0 = kotlin.C1942o0.d(r3, r4, r0, r1)
            d8.x r1 = r5.getProvider()
            boolean r2 = r1 instanceof d8.AndroidResourceImageProvider
            if (r2 == 0) goto L22
            int r2 = r0.getMainViewId()
            d8.a r1 = (d8.AndroidResourceImageProvider) r1
            int r1 = r1.getResId()
            r3.setImageViewResource(r2, r1)
            goto L53
        L22:
            boolean r2 = r1 instanceof d8.BitmapImageProvider
            if (r2 == 0) goto L34
            int r2 = r0.getMainViewId()
            d8.e r1 = (d8.BitmapImageProvider) r1
            android.graphics.Bitmap r1 = r1.getBitmap()
            r3.setImageViewBitmap(r2, r1)
            goto L53
        L34:
            boolean r2 = r1 instanceof kotlin.C1940n1
            if (r2 == 0) goto L46
            int r2 = r0.getMainViewId()
            f8.n1 r1 = (kotlin.C1940n1) r1
            android.net.Uri r1 = r1.a()
            r3.setImageViewUri(r2, r1)
            goto L53
        L46:
            boolean r2 = r1 instanceof d8.v
            if (r2 == 0) goto Lb3
            int r2 = r0.getMainViewId()
            d8.v r1 = (d8.v) r1
            d(r3, r2, r1)
        L53:
            d8.h r1 = r5.getColorFilterParams()
            if (r1 == 0) goto L5c
            a(r4, r3, r1, r0)
        L5c:
            d8.t r1 = r5.getModifier()
            kotlin.C1920h.e(r4, r3, r1, r0)
            int r4 = r5.getContentScale()
            m8.e$a r1 = m8.e.INSTANCE
            int r1 = r1.c()
            boolean r4 = m8.e.g(r4, r1)
            if (r4 == 0) goto Laa
            d8.t r4 = r5.getModifier()
            k8.f$a r1 = k8.f.a.f43437b
            r2 = 0
            java.lang.Object r4 = r4.f(r2, r1)
            m8.q r4 = (m8.q) r4
            if (r4 == 0) goto L87
            r8.d r4 = r4.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()
            goto L88
        L87:
            r4 = r2
        L88:
            r8.d$e r1 = r8.d.e.f64818a
            boolean r4 = kotlin.jvm.internal.s.e(r4, r1)
            if (r4 != 0) goto La8
            d8.t r4 = r5.getModifier()
            k8.f$b r5 = k8.f.b.f43438b
            java.lang.Object r4 = r4.f(r2, r5)
            m8.j r4 = (m8.j) r4
            if (r4 == 0) goto La2
            r8.d r2 = r4.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()
        La2:
            boolean r4 = kotlin.jvm.internal.s.e(r2, r1)
            if (r4 == 0) goto Laa
        La8:
            r4 = 1
            goto Lab
        Laa:
            r4 = 0
        Lab:
            int r5 = r0.getMainViewId()
            androidx.core.widget.l.c(r3, r5, r4)
            return
        Lb3:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "An unsupported ImageProvider type was used."
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.f.e(android.widget.RemoteViews, f8.m1, d8.n):void");
    }
}
