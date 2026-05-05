package nl.kruidvat.customer.ui.view;

import aa0.o;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.aswgandalf.model.GandalfIconLinkComponent;
import f70.e1;
import f70.k;
import f70.o0;
import f70.p0;
import f70.y0;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import m20.a;
import nl.kruidvat.customer.ui.view.MarqueeLongTextView;
import z30.p;

/* JADX INFO: compiled from: MarqueeLongTextView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 S2\u00020\u0001:\u0001)B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u0010\u0010\u0016\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u0013J\u001b\u0010!\u001a\u00020\n2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0011¢\u0006\u0004\b&\u0010\u0013J\r\u0010'\u001a\u00020\n¢\u0006\u0004\b'\u0010\fR\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00105\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010-R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00100R\u0016\u0010:\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00100R\u0016\u0010>\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00100R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010H\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00109R\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010P\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010MR\u0014\u0010R\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010M¨\u0006T"}, d2 = {"Lnl/kruidvat/customer/ui/view/MarqueeLongTextView;", "Landroid/widget/HorizontalScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ll30/j0;", "w", "()V", "E", "t", "x", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "", "getNextMessageText", "()Ljava/lang/String;", "B", a.f49006c, "G", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/MotionEvent;", "ev", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "getText", "", "Lcom/ovolab/aswgandalf/model/GandalfIconLinkComponent;", OTUXParamsKeys.OT_UX_LINKS, "setLinks", "(Ljava/util/List;)V", "color", "setTextColor", "(I)V", "getActualLink", "v", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "marqueeText", "b", "Ljava/lang/String;", "marqueeString", "c", "I", "textHeight", "d", "actualIndex", "e", "actualUrlLink", "f", OTUXParamsKeys.OT_UX_TEXT_COLOR, "g", "Z", "isScrollFinish", "h", "stringWidth", "i", "viewWidth", "", "j", "F", "verticalAnimationOffset", "", "k", "J", "verticalAnimationDuration", "l", "needMarqueeAnimation", "m", "Ljava/util/List;", "Ljava/lang/Runnable;", "n", "Ljava/lang/Runnable;", "runnableHorizontal", "o", "runnableVerticalOutAnimation", "p", "runnableVerticalEnd", "q", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class MarqueeLongTextView extends HorizontalScrollView {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f54785r = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private TextView marqueeText;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String marqueeString;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int textHeight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int actualIndex;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String actualUrlLink;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int textColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isScrollFinish;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int stringWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int viewWidth;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private float verticalAnimationOffset;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private long verticalAnimationDuration;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private boolean needMarqueeAnimation;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private List<GandalfIconLinkComponent> links;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final Runnable runnableHorizontal;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Runnable runnableVerticalOutAnimation;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final Runnable runnableVerticalEnd;

    /* JADX INFO: compiled from: MarqueeLongTextView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"nl/kruidvat/customer/ui/view/MarqueeLongTextView$b", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Ll30/j0;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements Animator.AnimatorListener {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            s.i(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            s.i(animation, "animation");
            MarqueeLongTextView.this.B();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            s.i(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            s.i(animation, "animation");
        }
    }

    /* JADX INFO: compiled from: MarqueeLongTextView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.ui.view.MarqueeLongTextView$endVerticalTransaction$1", f = "MarqueeLongTextView.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54803a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return MarqueeLongTextView.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f54803a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            String nextMessageText = MarqueeLongTextView.this.getNextMessageText();
            if (nextMessageText.length() > 0) {
                MarqueeLongTextView marqueeLongTextView = MarqueeLongTextView.this;
                String upperCase = nextMessageText.toUpperCase(Locale.ROOT);
                s.h(upperCase, "toUpperCase(...)");
                marqueeLongTextView.marqueeString = upperCase;
                TextView textView = MarqueeLongTextView.this.marqueeText;
                if (textView != null) {
                    textView.setText(nextMessageText);
                }
                MarqueeLongTextView.this.x();
                MarqueeLongTextView.this.runnableVerticalEnd.run();
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MarqueeLongTextView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.ui.view.MarqueeLongTextView$runnableHorizontal$1$1", f = "MarqueeLongTextView.kt", l = {R.styleable.AppCompatTheme_listMenuViewStyle, R.styleable.AppCompatTheme_listPopupWindowStyle, R.styleable.AppCompatTheme_listPreferredItemPaddingRight}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f54805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f54806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f54807c;

        /* JADX INFO: compiled from: MarqueeLongTextView.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.ui.view.MarqueeLongTextView$runnableHorizontal$1$1$1", f = "MarqueeLongTextView.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54809a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MarqueeLongTextView f54810b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l0 f54811c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(MarqueeLongTextView marqueeLongTextView, l0 l0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f54810b = marqueeLongTextView;
                this.f54811c = l0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f54810b, this.f54811c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f54809a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                this.f54810b.setScrollX(this.f54811c.f45121a);
                return j0.f45804a;
            }
        }

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return MarqueeLongTextView.this.new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x003f, code lost:
        
            if (r1 != 0) goto L27;
         */
        /* JADX WARN: Path cross not found for [B:27:0x0089, B:13:0x003f], limit reached: 31 */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009a -> B:13:0x003f). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r10.f54807c
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L36
                if (r1 == r4) goto L2c
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r10.f54805a
                kotlin.jvm.internal.l0 r1 = (kotlin.jvm.internal.l0) r1
                l30.v.b(r11)
                r5 = r1
                goto L3f
            L1a:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L22:
                int r1 = r10.f54806b
                java.lang.Object r5 = r10.f54805a
                kotlin.jvm.internal.l0 r5 = (kotlin.jvm.internal.l0) r5
                l30.v.b(r11)
                goto L87
            L2c:
                int r1 = r10.f54806b
                java.lang.Object r5 = r10.f54805a
                kotlin.jvm.internal.l0 r5 = (kotlin.jvm.internal.l0) r5
                l30.v.b(r11)
                goto L6e
            L36:
                l30.v.b(r11)
                kotlin.jvm.internal.l0 r11 = new kotlin.jvm.internal.l0
                r11.<init>()
                r5 = r11
            L3f:
                nl.kruidvat.customer.ui.view.MarqueeLongTextView r11 = nl.kruidvat.customer.ui.view.MarqueeLongTextView.this
                boolean r11 = nl.kruidvat.customer.ui.view.MarqueeLongTextView.n(r11)
                if (r11 != 0) goto L9d
                int r11 = r5.f45121a
                nl.kruidvat.customer.ui.view.MarqueeLongTextView r1 = nl.kruidvat.customer.ui.view.MarqueeLongTextView.this
                int r1 = nl.kruidvat.customer.ui.view.MarqueeLongTextView.l(r1)
                double r6 = (double) r1
                r8 = 4609434218613702656(0x3ff8000000000000, double:1.5)
                double r6 = r6 / r8
                int r1 = (int) r6
                if (r11 < r1) goto L58
                r11 = r4
                goto L59
            L58:
                r11 = 0
            L59:
                int r1 = r5.f45121a
                int r1 = r1 + r4
                r5.f45121a = r1
                r10.f54805a = r5
                r10.f54806b = r11
                r10.f54807c = r4
                r6 = 10
                java.lang.Object r1 = f70.y0.b(r6, r10)
                if (r1 != r0) goto L6d
                goto L9c
            L6d:
                r1 = r11
            L6e:
                f70.k2 r11 = f70.e1.c()
                nl.kruidvat.customer.ui.view.MarqueeLongTextView$d$a r6 = new nl.kruidvat.customer.ui.view.MarqueeLongTextView$d$a
                nl.kruidvat.customer.ui.view.MarqueeLongTextView r7 = nl.kruidvat.customer.ui.view.MarqueeLongTextView.this
                r8 = 0
                r6.<init>(r7, r5, r8)
                r10.f54805a = r5
                r10.f54806b = r1
                r10.f54807c = r3
                java.lang.Object r11 = f70.i.g(r11, r6, r10)
                if (r11 != r0) goto L87
                goto L9c
            L87:
                if (r1 == 0) goto L3f
                nl.kruidvat.customer.ui.view.MarqueeLongTextView r11 = nl.kruidvat.customer.ui.view.MarqueeLongTextView.this
                nl.kruidvat.customer.ui.view.MarqueeLongTextView.q(r11, r4)
                nl.kruidvat.customer.ui.view.MarqueeLongTextView r11 = nl.kruidvat.customer.ui.view.MarqueeLongTextView.this
                r10.f54805a = r5
                r10.f54806b = r1
                r10.f54807c = r2
                java.lang.Object r11 = nl.kruidvat.customer.ui.view.MarqueeLongTextView.s(r11, r10)
                if (r11 != r0) goto L3f
            L9c:
                return r0
            L9d:
                l30.j0 r11 = l30.j0.f45804a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.ui.view.MarqueeLongTextView.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MarqueeLongTextView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.ui.view.MarqueeLongTextView$showNextMessage$1$1", f = "MarqueeLongTextView.kt", l = {218, 219}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54812a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return MarqueeLongTextView.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (r6.G(r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r5.f54812a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r6)
                goto L37
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                l30.v.b(r6)
                goto L2c
            L1e:
                l30.v.b(r6)
                r5.f54812a = r3
                r3 = 2000(0x7d0, double:9.88E-321)
                java.lang.Object r6 = f70.y0.b(r3, r5)
                if (r6 != r0) goto L2c
                goto L36
            L2c:
                nl.kruidvat.customer.ui.view.MarqueeLongTextView r6 = nl.kruidvat.customer.ui.view.MarqueeLongTextView.this
                r5.f54812a = r2
                java.lang.Object r6 = nl.kruidvat.customer.ui.view.MarqueeLongTextView.s(r6, r5)
                if (r6 != r0) goto L37
            L36:
                return r0
            L37:
                l30.j0 r6 = l30.j0.f45804a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.ui.view.MarqueeLongTextView.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MarqueeLongTextView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.ui.view.MarqueeLongTextView$startHorizontalMarquee$1", f = "MarqueeLongTextView.kt", l = {239}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54814a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return MarqueeLongTextView.this.new f(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54814a;
            if (i11 == 0) {
                v.b(obj);
                this.f54814a = 1;
                if (y0.b(1000L, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            MarqueeLongTextView.this.isScrollFinish = false;
            MarqueeLongTextView.this.runnableHorizontal.run();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MarqueeLongTextView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"nl/kruidvat/customer/ui/view/MarqueeLongTextView$g", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Ll30/j0;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f54816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MarqueeLongTextView f54817b;

        g(TextView textView, MarqueeLongTextView marqueeLongTextView) {
            this.f54816a = textView;
            this.f54817b = marqueeLongTextView;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            s.i(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            s.i(animation, "animation");
            TextView textView = this.f54816a;
            if (textView != null) {
                textView.setTranslationY(this.f54817b.verticalAnimationOffset);
            }
            this.f54817b.v();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            s.i(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            s.i(animation, "animation");
        }
    }

    /* JADX INFO: compiled from: MarqueeLongTextView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.ui.view.MarqueeLongTextView", f = "MarqueeLongTextView.kt", l = {248, 249}, m = "startVerticalOutTransaction", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f54818a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f54820c;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f54818a = obj;
            this.f54820c |= Integer.MIN_VALUE;
            return MarqueeLongTextView.this.G(this);
        }
    }

    /* JADX INFO: compiled from: MarqueeLongTextView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.ui.view.MarqueeLongTextView$startVerticalOutTransaction$2", f = "MarqueeLongTextView.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class i extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54821a;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return MarqueeLongTextView.this.new i(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((i) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f54821a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            MarqueeLongTextView.this.runnableVerticalOutAnimation.run();
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MarqueeLongTextView(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(MarqueeLongTextView marqueeLongTextView) {
        marqueeLongTextView.E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B() {
        H();
        TextView textView = this.marqueeText;
        if (textView != null) {
            textView.setTextColor(this.textColor);
        }
        TextView textView2 = this.marqueeText;
        if (textView2 != null) {
            textView2.setText(this.marqueeString);
        }
        te0.i.a(this, new z30.a() { // from class: te0.f
            @Override // z30.a
            public final Object invoke() {
                return MarqueeLongTextView.C(this.f73690a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(MarqueeLongTextView marqueeLongTextView) {
        marqueeLongTextView.x();
        Handler handler = marqueeLongTextView.getHandler();
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        if (marqueeLongTextView.needMarqueeAnimation) {
            marqueeLongTextView.D();
        } else {
            k.d(p0.a(e1.a()), null, null, marqueeLongTextView.new e(null), 3, null);
        }
        return j0.f45804a;
    }

    private final void D() {
        if (this.marqueeString.length() > 0) {
            k.d(p0.a(e1.a()), null, null, new f(null), 3, null);
        }
    }

    private final void E() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -this.verticalAnimationOffset);
        final TextView textView = this.marqueeText;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: te0.h
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                MarqueeLongTextView.F(textView, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new g(textView, this));
        valueAnimatorOfFloat.setDuration(this.verticalAnimationDuration);
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(TextView textView, ValueAnimator it) {
        s.i(it, "it");
        Object animatedValue = it.getAnimatedValue();
        s.g(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (textView != null) {
            textView.setTranslationY(fFloatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (f70.i.g(r7, r2, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object G(kotlin.coroutines.Continuation<? super l30.j0> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof nl.kruidvat.customer.ui.view.MarqueeLongTextView.h
            if (r0 == 0) goto L13
            r0 = r7
            nl.kruidvat.customer.ui.view.MarqueeLongTextView$h r0 = (nl.kruidvat.customer.ui.view.MarqueeLongTextView.h) r0
            int r1 = r0.f54820c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f54820c = r1
            goto L18
        L13:
            nl.kruidvat.customer.ui.view.MarqueeLongTextView$h r0 = new nl.kruidvat.customer.ui.view.MarqueeLongTextView$h
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f54818a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f54820c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            l30.v.b(r7)
            goto L61
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            l30.v.b(r7)
            goto L4e
        L38:
            l30.v.b(r7)
            java.lang.String r7 = r6.marqueeString
            int r7 = r7.length()
            if (r7 <= 0) goto L64
            r0.f54820c = r4
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r7 = f70.y0.b(r4, r0)
            if (r7 != r1) goto L4e
            goto L60
        L4e:
            f70.k2 r7 = f70.e1.c()
            nl.kruidvat.customer.ui.view.MarqueeLongTextView$i r2 = new nl.kruidvat.customer.ui.view.MarqueeLongTextView$i
            r4 = 0
            r2.<init>(r4)
            r0.f54820c = r3
            java.lang.Object r7 = f70.i.g(r7, r2, r0)
            if (r7 != r1) goto L61
        L60:
            return r1
        L61:
            l30.j0 r7 = l30.j0.f45804a
            return r7
        L64:
            l30.j0 r7 = l30.j0.f45804a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.ui.view.MarqueeLongTextView.G(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void H() {
        List<GandalfIconLinkComponent> listN = this.links;
        if (listN == null) {
            listN = u.n();
        }
        int size = listN.size();
        List<GandalfIconLinkComponent> list = this.links;
        if (list != null) {
            int i11 = this.actualIndex;
            if (i11 < size - 1) {
                this.actualIndex = i11 + 1;
            } else {
                this.actualIndex = 0;
            }
            GandalfIconLinkComponent gandalfIconLinkComponent = list.get(this.actualIndex);
            String localizedUrl = gandalfIconLinkComponent.getLocalizedUrl();
            if (localizedUrl == null) {
                localizedUrl = "";
            }
            this.actualUrlLink = localizedUrl;
            String linkName = gandalfIconLinkComponent.getLinkName();
            this.marqueeString = linkName != null ? linkName : "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getNextMessageText() {
        int i11 = this.actualIndex;
        List<GandalfIconLinkComponent> listN = this.links;
        if (listN == null) {
            listN = u.n();
        }
        int size = listN.size();
        List<GandalfIconLinkComponent> list = this.links;
        if (list == null) {
            return "";
        }
        String linkName = list.get(i11 < size + (-1) ? i11 + 1 : 0).getLinkName();
        return linkName == null ? "" : linkName;
    }

    private final void t() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.verticalAnimationOffset, 0.0f);
        final TextView textView = this.marqueeText;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: te0.g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                MarqueeLongTextView.u(textView, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new b());
        valueAnimatorOfFloat.setDuration(this.verticalAnimationDuration);
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(TextView textView, ValueAnimator it) {
        s.i(it, "it");
        Object animatedValue = it.getAnimatedValue();
        s.g(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (textView != null) {
            textView.setTranslationY(fFloatValue);
        }
    }

    private final void w() {
        removeAllViews();
        this.marqueeText = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        TextView textView = this.marqueeText;
        if (textView != null) {
            textView.setLayoutParams(layoutParams);
        }
        TextView textView2 = this.marqueeText;
        if (textView2 != null) {
            textView2.setGravity(16);
        }
        TextView textView3 = this.marqueeText;
        if (textView3 != null) {
            textView3.setTextSize(11.0f);
        }
        Typeface typefaceH = d7.h.h(getContext(), nl.kruidvat.voordeelkaart.R.font.kruidvat_regular);
        TextView textView4 = this.marqueeText;
        if (textView4 != null) {
            textView4.setTypeface(typefaceH);
        }
        addView(this.marqueeText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        Float fValueOf;
        int i11;
        int iMeasureText;
        TextPaint paint;
        TextPaint paint2;
        this.stringWidth = 0;
        this.viewWidth = 0;
        TextView textView = this.marqueeText;
        if (textView == null || (paint2 = textView.getPaint()) == null) {
            fValueOf = null;
        } else {
            TextView textView2 = this.marqueeText;
            fValueOf = Float.valueOf(paint2.measureText(String.valueOf(textView2 != null ? textView2.getText() : null)));
        }
        int iFloatValue = fValueOf != null ? (int) fValueOf.floatValue() : 0;
        this.stringWidth = iFloatValue;
        this.needMarqueeAnimation = ((long) o.a(iFloatValue)) > ((long) o.a(getMeasuredWidth()));
        int i12 = this.stringWidth;
        while (true) {
            i11 = this.viewWidth;
            if (i11 >= i12) {
                break;
            }
            TextView textView3 = this.marqueeText;
            String strValueOf = String.valueOf(textView3 != null ? textView3.getText() : null);
            TextView textView4 = this.marqueeText;
            if (textView4 != null) {
                String upperCase = (" " + strValueOf + "\u3000").toUpperCase(Locale.ROOT);
                s.h(upperCase, "toUpperCase(...)");
                textView4.setText(upperCase);
            }
            TextView textView5 = this.marqueeText;
            if (textView5 == null || (paint = textView5.getPaint()) == null) {
                iMeasureText = 0;
            } else {
                TextView textView6 = this.marqueeText;
                iMeasureText = (int) paint.measureText(String.valueOf(textView6 != null ? textView6.getText() : null));
            }
            this.viewWidth = iMeasureText;
        }
        TextView textView7 = this.marqueeText;
        if (textView7 != null) {
            textView7.setWidth(i11);
        }
        TextView textView8 = this.marqueeText;
        if (textView8 != null) {
            String upperCase2 = this.marqueeString.toUpperCase(Locale.ROOT);
            s.h(upperCase2, "toUpperCase(...)");
            textView8.setText(upperCase2);
        }
        TextView textView9 = this.marqueeText;
        if (textView9 != null) {
            textView9.setHeight(this.textHeight);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(MarqueeLongTextView marqueeLongTextView) {
        k.d(p0.a(e1.a()), null, null, marqueeLongTextView.new d(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(MarqueeLongTextView marqueeLongTextView) {
        marqueeLongTextView.t();
    }

    /* JADX INFO: renamed from: getActualLink, reason: from getter */
    public final String getActualUrlLink() {
        return this.actualUrlLink;
    }

    /* JADX INFO: renamed from: getText, reason: from getter */
    public final String getMarqueeString() {
        return this.marqueeString;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        s.i(ev2, "ev");
        return true;
    }

    public final void setLinks(List<GandalfIconLinkComponent> links) {
        s.i(links, "links");
        this.links = links;
        this.actualIndex = -1;
        B();
    }

    public final void setTextColor(int color) {
        this.textColor = color;
        TextView textView = this.marqueeText;
        if (textView != null) {
            textView.setTextColor(color);
        }
    }

    public final void v() {
        setScrollX(0);
        k.d(p0.a(e1.c()), null, null, new c(null), 3, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MarqueeLongTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarqueeLongTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        this.marqueeString = "";
        this.textHeight = 20;
        this.actualUrlLink = "";
        this.textColor = Color.rgb(255, 255, 255);
        this.isScrollFinish = true;
        this.stringWidth = 100;
        this.verticalAnimationOffset = 80.0f;
        this.verticalAnimationDuration = 500L;
        this.needMarqueeAnimation = true;
        w();
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.runnableHorizontal = new Runnable() { // from class: te0.c
            @Override // java.lang.Runnable
            public final void run() {
                MarqueeLongTextView.y(this.f73687a);
            }
        };
        this.runnableVerticalOutAnimation = new Runnable() { // from class: te0.d
            @Override // java.lang.Runnable
            public final void run() {
                MarqueeLongTextView.A(this.f73688a);
            }
        };
        this.runnableVerticalEnd = new Runnable() { // from class: te0.e
            @Override // java.lang.Runnable
            public final void run() {
                MarqueeLongTextView.z(this.f73689a);
            }
        };
    }

    public /* synthetic */ MarqueeLongTextView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
