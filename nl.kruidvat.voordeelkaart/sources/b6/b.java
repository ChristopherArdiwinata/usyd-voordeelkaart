package b6;

import android.content.Context;
import android.graphics.Typeface;
import b6.x;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.u;

/* JADX INFO: compiled from: AndroidFontLoader.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0003\u001a\n \r*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, d2 = {"Lb6/b;", "Lb6/l0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lb6/l;", "font", "Landroid/graphics/Typeface;", "d", "(Lb6/l;)Landroid/graphics/Typeface;", "c", "(Lb6/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin.jvm.PlatformType", "a", "Landroid/content/Context;", "", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "cacheKey", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Object cacheKey;

    /* JADX INFO: compiled from: AndroidFontLoader.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.text.font.AndroidFontLoader", f = "AndroidFontLoader.android.kt", l = {R.styleable.AppCompatTheme_colorControlNormal, R.styleable.AppCompatTheme_colorPrimary}, m = "awaitLoad", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9686b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f9688d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f9686b = obj;
            this.f9688d |= Integer.MIN_VALUE;
            return b.this.c(null, this);
        }
    }

    public b(Context context) {
        this.context = context.getApplicationContext();
    }

    @Override // b6.l0
    /* JADX INFO: renamed from: b, reason: from getter */
    public Object getCacheKey() {
        return this.cacheKey;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // b6.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(b6.l r6, kotlin.coroutines.Continuation<? super android.graphics.Typeface> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof b6.b.a
            if (r0 == 0) goto L13
            r0 = r7
            b6.b$a r0 = (b6.b.a) r0
            int r1 = r0.f9688d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9688d = r1
            goto L18
        L13:
            b6.b$a r0 = new b6.b$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f9686b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f9688d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.f9685a
            b6.l r6 = (b6.l) r6
            l30.v.b(r7)
            goto L57
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            l30.v.b(r7)
            return r7
        L3c:
            l30.v.b(r7)
            boolean r7 = r6 instanceof b6.a
            if (r7 != 0) goto L7d
            boolean r7 = r6 instanceof b6.ResourceFont
            if (r7 == 0) goto L66
            r7 = r6
            b6.t0 r7 = (b6.ResourceFont) r7
            android.content.Context r2 = r5.context
            r0.f9685a = r6
            r0.f9688d = r3
            java.lang.Object r7 = b6.c.b(r7, r2, r0)
            if (r7 != r1) goto L57
            return r1
        L57:
            android.graphics.Typeface r7 = (android.graphics.Typeface) r7
            b6.t0 r6 = (b6.ResourceFont) r6
            b6.d0 r6 = r6.getVariationSettings()
            android.content.Context r0 = r5.context
            android.graphics.Typeface r6 = b6.s0.c(r7, r6, r0)
            return r6
        L66:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unknown font type: "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r7.<init>(r6)
            throw r7
        L7d:
            b6.a r6 = (b6.a) r6
            r6.d()
            r0.f9688d = r4
            r6 = 0
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: b6.b.c(b6.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // b6.l0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Typeface a(l font) {
        Object objB;
        Typeface typefaceC;
        if (font instanceof b6.a) {
            ((b6.a) font).d();
            throw null;
        }
        if (!(font instanceof ResourceFont)) {
            return null;
        }
        ResourceFont resourceFont = (ResourceFont) font;
        int loadingStrategy = resourceFont.getLoadingStrategy();
        x.Companion companion = x.INSTANCE;
        if (x.e(loadingStrategy, companion.b())) {
            typefaceC = c.c(resourceFont, this.context);
        } else {
            if (!x.e(loadingStrategy, companion.c())) {
                if (x.e(loadingStrategy, companion.a())) {
                    throw new UnsupportedOperationException("Unsupported Async font load path");
                }
                throw new IllegalArgumentException("Unknown loading type " + ((Object) x.g(resourceFont.getLoadingStrategy())));
            }
            try {
                u.Companion companion2 = l30.u.INSTANCE;
                objB = l30.u.b(c.c((ResourceFont) font, this.context));
            } catch (Throwable th2) {
                u.Companion companion3 = l30.u.INSTANCE;
                objB = l30.u.b(l30.v.a(th2));
            }
            typefaceC = (Typeface) (l30.u.g(objB) ? null : objB);
        }
        return s0.c(typefaceC, resourceFont.getVariationSettings(), this.context);
    }
}
