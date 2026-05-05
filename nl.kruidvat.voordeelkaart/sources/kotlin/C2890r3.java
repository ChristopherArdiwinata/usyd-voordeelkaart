package kotlin;

import android.util.Patterns;
import b3.RoundedCornerShape;
import b3.g;
import b6.FontWeight;
import c6.a0;
import c6.t;
import c80.AccessibleIconParams;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import da0.GroupOption;
import da0.QuantityUpdate;
import ee0.l0;
import f70.g1;
import f70.k;
import f70.o0;
import j$.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C1815d0;
import kotlin.C1840j1;
import kotlin.C1851m0;
import kotlin.C1864p1;
import kotlin.C1876s1;
import kotlin.C3007e2;
import kotlin.C3027g2;
import kotlin.C3036h1;
import kotlin.C3047i2;
import kotlin.C3067k2;
import kotlin.C3096n1;
import kotlin.C3126q1;
import kotlin.C3156t4;
import kotlin.C3232b1;
import kotlin.C3238b7;
import kotlin.C3387l6;
import kotlin.C3402m6;
import kotlin.C3423nc;
import kotlin.C3430o4;
import kotlin.C3437ob;
import kotlin.C3482rb;
import kotlin.C3493s7;
import kotlin.C3540vb;
import kotlin.C3559x2;
import kotlin.C3571y0;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC1438s;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3409md;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.KeyboardOptions;
import kotlin.Metadata;
import kotlin.a9;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.ed;
import kotlin.eg;
import kotlin.fe;
import kotlin.g9;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s;
import kotlin.oa;
import l30.j0;
import l30.v;
import l6.i;
import l6.x;
import l9.w;
import n2.k1;
import n2.v2;
import n5.g;
import nl.kruidvat.customer.app.network.powerreviews.Review;
import o4.e;
import o4.m;
import pa0.c;
import t2.a4;
import t2.e3;
import t2.f0;
import t2.h3;
import t2.j;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import t2.y;
import td0.PdpReviewUiModel;
import u5.g0;
import u5.i0;
import u5.w;
import v2.f;
import v2.r0;
import v4.r1;
import x5.TextStyle;
import xc0.Step;
import xc0.j1;
import z30.a;
import z30.l;
import z30.p;
import z30.q;
import z30.r;

/* JADX INFO: renamed from: qd0.r3, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: ProductDetailScreenBottomSheets.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0011\u001a?\u0010\u0007\u001a\u00020\u00032 \u0010\u0004\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a9\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aO\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u0018\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a%\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a?\u0010!\u001a\u00020\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00112\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b!\u0010\"\u001a\u001d\u0010#\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b#\u0010\u0019\u001a+\u0010%\u001a\u00020\u00032\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b%\u0010&\u001a\u001d\u0010'\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b'\u0010\u0019\u001a\u0085\u0002\u0010<\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010\u001a2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00022\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00112\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00112\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00112\b\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\n\u001a\u00020\t2\u0006\u00103\u001a\u0002022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u00030\u000b2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u00030\u000b2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u00030\u000b2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00030\u000b2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u000b2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b<\u0010=\u001ay\u0010F\u001a\u00020\u00032\u0006\u0010>\u001a\u0002042\u0014\u0010B\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020A\u0018\u00010?2\u0006\u0010C\u001a\u0002022\u0006\u0010D\u001a\u0002022\u0006\u0010E\u001a\u0002022\b\u0010,\u001a\u0004\u0018\u00010\u00022\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\bF\u0010G¨\u0006Q²\u0006\u000e\u0010H\u001a\u00020\u00018\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010I\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010J\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010K\u001a\u0002028\n@\nX\u008a\u008e\u0002²\u0006\f\u0010L\u001a\u0002028\nX\u008a\u0084\u0002²\u0006\f\u0010M\u001a\u0002028\nX\u008a\u0084\u0002²\u0006\f\u0010N\u001a\u0002028\nX\u008a\u0084\u0002²\u0006\u0010\u0010O\u001a\u0004\u0018\u00010\u00028\n@\nX\u008a\u008e\u0002²\u0006\f\u0010P\u001a\u0002028\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function3;", "Lda0/q;", "", "Ll30/j0;", "onReportCompleted", "Lkotlin/Function0;", "onDismiss", "T1", "(Lz30/q;Lz30/a;Lz3/q;I)V", "Lda0/r;", "currentSorting", "Lkotlin/Function1;", "onChosenSorting", "s2", "(Lda0/r;Lz30/l;Lz30/a;Lz3/q;I)V", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "currentVariant", "", "variants", "Lca0/s;", "variantType", "onVariantSelected", "y2", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/util/List;Lca0/s;Lz30/l;Lz30/a;Lz3/q;I)V", "i1", "(Lz30/a;Lz3/q;I)V", "", "userPoints", "r1", "(ILz30/a;Lz3/q;I)V", "values", "Lda0/p;", "onUpdateQuantity", "w1", "(Ljava/util/List;Lz30/l;Lz30/a;Lz3/q;I)V", "A1", "onLogin", "l1", "(Lz30/a;Lz30/a;Lz3/q;I)V", "D1", "totalReviews", "Lm9/a;", "Ltd0/a;", "reviews", "currentSearchTerm", "upvotedReviews", "downvotedReviews", "reportedReviews", "Lpa0/c$a$c;", "confirmationToastEvent", "", "updatedSorting", "Lnl/kruidvat/customer/app/network/powerreviews/Review;", "onLikeReview", "onDislikeReview", "onReport", "onConfirmationToastDismiss", "onSelectSorting", "onSearchReviewTerm", "onDeleteReviewTerm", "C0", "(Ljava/lang/Integer;Lm9/a;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lpa0/c$a$c;Lda0/r;ZLz30/a;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/l;Lz30/a;Lz3/q;III)V", "review", "Ll30/s;", "", "j$/time/temporal/ChronoUnit", "elapsedTime", "isLiked", "isDisliked", "isReported", "G1", "(Lnl/kruidvat/customer/app/network/powerreviews/Review;Ll30/s;ZZZLjava/lang/String;Lz30/a;Lz30/a;Lz30/a;Lz3/q;I)V", "reportReason", "email", "comment", "showReasonBottomSheet", "emailIsFocused", "commentIsFocused", "isEmailValidLength", "currentText", "pressed", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2890r3 {

    /* JADX INFO: renamed from: qd0.r3$a */
    /* JADX INFO: compiled from: ProductDetailScreenBottomSheets.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.ProductDetailScreenBottomSheetsKt$AllReviewsBottomSheet$1$1$1", f = "ProductDetailScreenBottomSheets.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62956a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f62956a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: qd0.r3$b */
    /* JADX INFO: compiled from: ProductDetailScreenBottomSheets.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.ProductDetailScreenBottomSheetsKt$AllReviewsBottomSheet$1$1$3", f = "ProductDetailScreenBottomSheets.kt", l = {1162}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3493s7 f62958b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C3493s7 c3493s7, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f62958b = c3493s7;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f62958b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f62957a;
            if (i11 == 0) {
                v.b(obj);
                C3493s7 c3493s7 = this.f62958b;
                this.f62957a = 1;
                if (c3493s7.o(this) == objF) {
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

    /* JADX INFO: renamed from: qd0.r3$c */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f62959a = new c();

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(Review.Media media) {
            return null;
        }
    }

    /* JADX INFO: renamed from: qd0.r3$d */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f62960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f62961b;

        public d(l lVar, List list) {
            this.f62960a = lVar;
            this.f62961b = list;
        }

        public final Object a(int i11) {
            return this.f62960a.invoke(this.f62961b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: qd0.r3$e */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements r<v2.f, Integer, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f62962a;

        public e(List list) {
            this.f62962a = list;
        }

        public final void a(v2.f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            if ((i12 & 6) == 0) {
                i13 = (interfaceC3901q.X(fVar) ? 4 : 2) | i12;
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(802480018, i13, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            Review.Media media = (Review.Media) this.f62962a.get(i11);
            interfaceC3901q.Y(-1476442332);
            C3126q1.b("https://" + media.getUri(), s4.f.a(x3.r(o4.m.INSTANCE, k00.a.g(80, interfaceC3901q, 6)), g.c(i.j(8))), null, null, null, null, null, interfaceC3901q, 0, R.styleable.AppCompatTheme_windowMinWidthMajor);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ j0 f(v2.f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: qd0.r3$f */
    /* JADX INFO: compiled from: ProductDetailScreenBottomSheets.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f62963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f62964b;

        static {
            int[] iArr = new int[EnumC1438s.values().length];
            try {
                iArr[EnumC1438s.Size.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1438s.Color.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f62963a = iArr;
            int[] iArr2 = new int[ChronoUnit.values().length];
            try {
                iArr2[ChronoUnit.DAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ChronoUnit.MONTHS.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ChronoUnit.YEARS.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f62964b = iArr2;
        }
    }

    public static final void A1(z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<j0> onDismiss = aVar;
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(992832839);
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901qJ.G(onDismiss) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(992832839, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.NotifyEnabledBottomSheet (ProductDetailScreenBottomSheets.kt:917)");
            }
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: qd0.q1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C2890r3.B1((EnumC3523u7) obj));
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(x3.h(o4.m.INSTANCE, 0.0f, 1, null), C3430o4.T(true, (l) objE, interfaceC3901qJ, 54, 0), s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close_icon, interfaceC3901qJ, 6), null, ce0.a.c(), 0L, null, null, 0L, 0.0f, true, 0.0f, false, null, null, aVar, null, null, null, null, C2872o0.f62914a.t(), interfaceC3901q2, (z4.c.f91912g << 6) | 24582, ((i12 << 15) & 458752) | 6, 6, 1014760);
            onDismiss = aVar;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: qd0.r1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2890r3.C1(onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:49:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a0 A[PHI: r4
      0x01a0: PHI (r4v16 java.lang.String) = (r4v14 java.lang.String), (r4v23 java.lang.String) binds: [B:56:0x01b4, B:48:0x019b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x024e A[PHI: r3
      0x024e: PHI (r3v14 java.lang.String) = (r3v13 java.lang.String), (r3v24 java.lang.String) binds: [B:73:0x025b, B:67:0x0249] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 A2(kotlin.EnumC1438s r71, java.util.List r72, com.ovolab.asw.consumer2.network.model.product.Product r73, final z30.l r74, o4.m r75, final z30.a r76, kotlin.InterfaceC3901q r77, int r78) {
        /*
            Method dump skipped, instruction units count: 747
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2890r3.A2(ca0.s, java.util.List, com.ovolab.asw.consumer2.network.model.product.Product, z30.l, o4.m, z30.a, z3.q, int):l30.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B1(EnumC3523u7 it) {
        s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B2(l lVar, z30.a aVar, Product it) {
        s.i(it, "it");
        lVar.invoke(it);
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void C0(final java.lang.Integer r35, final m9.a<td0.PdpReviewUiModel> r36, java.lang.String r37, final java.util.List<java.lang.Integer> r38, final java.util.List<java.lang.Integer> r39, final java.util.List<java.lang.Integer> r40, final pa0.c.a.C0942c r41, final da0.r r42, final boolean r43, final z30.a<l30.j0> r44, final z30.l<? super nl.kruidvat.customer.app.network.powerreviews.Review, l30.j0> r45, final z30.l<? super nl.kruidvat.customer.app.network.powerreviews.Review, l30.j0> r46, final z30.l<? super nl.kruidvat.customer.app.network.powerreviews.Review, l30.j0> r47, final z30.l<? super pa0.c.a.C0942c, l30.j0> r48, final z30.a<l30.j0> r49, final z30.l<? super java.lang.String, l30.j0> r50, final z30.a<l30.j0> r51, kotlin.InterfaceC3901q r52, final int r53, final int r54, final int r55) {
        /*
            Method dump skipped, instruction units count: 862
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2890r3.C0(java.lang.Integer, m9.a, java.lang.String, java.util.List, java.util.List, java.util.List, pa0.c$a$c, da0.r, boolean, z30.a, z30.l, z30.l, z30.l, z30.l, z30.a, z30.l, z30.a, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C1(z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        A1(aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C2(Product product, List list, EnumC1438s enumC1438s, l lVar, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        y2(product, list, enumC1438s, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D0(EnumC3523u7 it) {
        s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    public static final void D1(z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<j0> onDismiss = aVar;
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-2081165762);
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901qJ.G(onDismiss) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2081165762, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.ReviewExplanationBottomSheet (ProductDetailScreenBottomSheets.kt:1065)");
            }
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: qd0.f2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C2890r3.E1((EnumC3523u7) obj));
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(x3.A(x3.h(o4.m.INSTANCE, 0.0f, 1, null), null, false, 3, null), C3430o4.T(true, (l) objE, interfaceC3901qJ, 54, 0), s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close_icon, interfaceC3901qJ, 6), null, ce0.a.c(), 0L, null, null, 0L, 0.0f, true, 0.0f, false, null, null, aVar, null, null, null, null, C2872o0.f62914a.p(), interfaceC3901q2, (z4.c.f91912g << 6) | 24582, ((i12 << 15) & 458752) | 6, 6, 1014760);
            onDismiss = aVar;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: qd0.g2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2890r3.F1(onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g1 E0(final C1876s1 c1876s1, o0 o0Var, final C3493s7 c3493s7, final z30.a aVar) {
        C1840j1 destination;
        C1815d0 c1815d0S = c1876s1.s();
        return s.e((c1815d0S == null || (destination = c1815d0S.getDestination()) == null) ? null : destination.r(), "reviews_search") ? k.d(o0Var, null, null, new a(null), 3, null).W0(new l() { // from class: qd0.t2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C2890r3.F0(c1876s1, (Throwable) obj);
            }
        }) : k.d(o0Var, null, null, new b(c3493s7, null), 3, null).W0(new l() { // from class: qd0.u2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C2890r3.G0(c3493s7, aVar, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E1(EnumC3523u7 it) {
        s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F0(C1876s1 c1876s1, Throwable th2) {
        c1876s1.V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F1(z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        D1(aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G0(C3493s7 c3493s7, z30.a aVar, Throwable th2) {
        if (!c3493s7.p()) {
            aVar.invoke();
        }
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x07da  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x07e6  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x07ea  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0864  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0877  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0885  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0890  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0898  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x08c6  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x08cb  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x08d7  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x08da  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0b59  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0b98  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0b9b  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0ba0  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0ba3  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0bb9  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0ee8  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0eed  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0ef9  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0efc  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x1059  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x1066  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x106b  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x1077  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x107a  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x10da  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x10e7  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x10ec  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x10f8  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x10fb  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x1294  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x12e7  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x12f3  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x12f7  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x1357  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x1363  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x1367  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x13a8  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x13d2  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x13d4  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x13e4  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x1417  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x1423  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x1427  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x1457  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x145c  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x14a8  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x14fa  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x1524  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x1526  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x1537  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x156a  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x1576  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x157a  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x15aa  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x15af  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x15f6  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x1642  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x1653  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x1658  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x1662  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x1666  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x168d  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x16a0  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x16bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void G1(final nl.kruidvat.customer.app.network.powerreviews.Review r83, final l30.s<java.lang.Long, ? extends j$.time.temporal.ChronoUnit> r84, final boolean r85, final boolean r86, final boolean r87, final java.lang.String r88, final z30.a<l30.j0> r89, final z30.a<l30.j0> r90, final z30.a<l30.j0> r91, kotlin.InterfaceC3901q r92, final int r93) {
        /*
            Method dump skipped, instruction units count: 5877
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2890r3.G1(nl.kruidvat.customer.app.network.powerreviews.Review, l30.s, boolean, boolean, boolean, java.lang.String, z30.a, z30.a, z30.a, z3.q, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H0(final C1876s1 c1876s1, final c.a.C0942c c0942c, final l lVar, final InterfaceC3409md interfaceC3409md, final String str, final z30.a aVar, final Integer num, final da0.r rVar, final boolean z11, final z30.a aVar2, final m9.a aVar3, final List list, final List list2, final List list3, final l lVar2, final l lVar3, final l lVar4, final l lVar5, o4.m modifier, z30.a aVar4, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        boolean z12;
        boolean z13;
        C1840j1 destination;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q2.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q2.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(447163443, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.AllReviewsBottomSheet.<anonymous> (ProductDetailScreenBottomSheets.kt:1173)");
            }
            C1815d0 c1815d0S = c1876s1.s();
            boolean zE = s.e((c1815d0S == null || (destination = c1815d0S.getDestination()) == null) ? null : destination.r(), "reviews_search");
            boolean zG = interfaceC3901q2.G(c1876s1);
            Object objE = interfaceC3901q2.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: qd0.m2
                    @Override // z30.a
                    public final Object invoke() {
                        return C2890r3.I0(c1876s1);
                    }
                };
                interfaceC3901q2.w(objE);
            }
            d0.d.a(zE, (z30.a) objE, interfaceC3901q2, 0, 0);
            o4.m mVarH = x3.h(modifier, 0.0f, 1, null);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, mVarH);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            y yVar = y.f70889a;
            o4.m mVarP = e3.p(x3.h(modifier, 0.0f, 1, null), k00.a.g(16, interfaceC3901q2, 6), 0.0f, 2, null);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), companion.k(), interfaceC3901q2, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q2, mVarP);
            z30.a<n5.g> aVarB2 = companion2.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB2);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            boolean zX = interfaceC3901q2.X(interfaceC3409md) | interfaceC3901q2.X(str) | interfaceC3901q2.G(c1876s1) | interfaceC3901q2.X(aVar) | interfaceC3901q2.X(num) | interfaceC3901q2.d(rVar.ordinal()) | interfaceC3901q2.b(z11) | interfaceC3901q2.X(aVar2) | interfaceC3901q2.G(aVar3) | interfaceC3901q2.G(list) | interfaceC3901q2.G(list2) | interfaceC3901q2.G(list3) | interfaceC3901q2.X(lVar2) | interfaceC3901q2.X(lVar3) | interfaceC3901q2.X(lVar4) | interfaceC3901q2.X(lVar5);
            Object objE2 = interfaceC3901q2.E();
            if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                z12 = true;
                z13 = false;
                objE2 = new l() { // from class: qd0.n2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2890r3.J0(interfaceC3409md, str, c1876s1, aVar, num, rVar, z11, aVar2, aVar3, list, list2, list3, lVar2, lVar3, lVar4, lVar5, (C1864p1) obj);
                    }
                };
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.w(objE2);
            } else {
                z12 = true;
                z13 = false;
            }
            g9.f(c1876s1, "reviews", null, null, null, null, null, null, null, (l) objE2, interfaceC3901q2, 48, 508);
            interfaceC3901q2.y();
            boolean z14 = c0942c != null ? z12 : z13;
            List listE = u.e(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_report_confirmation_message_description));
            boolean zX2 = interfaceC3901q2.X(c0942c) | interfaceC3901q2.X(lVar);
            Object objE3 = interfaceC3901q2.E();
            if (zX2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.a() { // from class: qd0.o2
                    @Override // z30.a
                    public final Object invoke() {
                        return C2890r3.g1(c0942c, lVar);
                    }
                };
                interfaceC3901q2.w(objE3);
            }
            eg.o(null, z14, 0L, nl.kruidvat.voordeelkaart.R.string.pdp_reviews_report_confirmation_message_title, listE, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (z30.a) objE3, interfaceC3901q2, 27648, 0, 2021);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H1(Review review, i0 semantics) {
        Float rating;
        s.i(semantics, "$this$semantics");
        Review.Metrics metrics = review.getMetrics();
        g0.b0(semantics, ((metrics == null || (rating = metrics.getRating()) == null) ? null : Double.valueOf(rating.floatValue())) + "Sterren");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I0(C1876s1 c1876s1) {
        c1876s1.V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I1(String str, i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.b0(semantics, str);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J0(final InterfaceC3409md interfaceC3409md, final String str, final C1876s1 c1876s1, final z30.a aVar, final Integer num, final da0.r rVar, final boolean z11, final z30.a aVar2, final m9.a aVar3, final List list, final List list2, final List list3, final l lVar, final l lVar2, final l lVar3, final l lVar4, C1864p1 KVNavHost) {
        s.i(KVNavHost, "$this$KVNavHost");
        g9.s.c(KVNavHost, "reviews", null, null, null, null, null, null, null, h4.m.c(2103453985, true, new r() { // from class: qd0.e3
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return C2890r3.K0(interfaceC3409md, str, c1876s1, aVar, num, rVar, z11, aVar2, aVar3, list, list2, list3, lVar, lVar2, lVar3, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, "reviews_search", null, null, null, null, null, null, null, h4.m.c(-228840566, true, new r() { // from class: qd0.f3
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return C2890r3.a1(str, lVar4, c1876s1, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J1(i0 clearAndSetSemantics) {
        s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K0(final InterfaceC3409md interfaceC3409md, final String str, final C1876s1 c1876s1, final z30.a aVar, final Integer num, final da0.r rVar, final boolean z11, final z30.a aVar2, final m9.a aVar3, final List list, final List list2, final List list3, final l lVar, final l lVar2, final l lVar3, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(composable, "$this$composable");
        s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(2103453985, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.AllReviewsBottomSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreenBottomSheets.kt:1185)");
        }
        m.Companion companion = o4.m.INSTANCE;
        o4.m mVarH = x3.h(companion, 0.0f, 1, null);
        InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
        int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
        InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
        o4.m mVarE = o4.k.e(interfaceC3901q, mVarH);
        g.Companion companion2 = n5.g.INSTANCE;
        z30.a<n5.g> aVarB = companion2.b();
        if (interfaceC3901q.l() == null) {
            C3873m.d();
        }
        interfaceC3901q.J();
        if (interfaceC3901q.getInserting()) {
            interfaceC3901q.M(aVarB);
        } else {
            interfaceC3901q.u();
        }
        InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
        C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
        C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
        C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
        C3970z5.g(interfaceC3901qC, companion2.a());
        C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
        t2.j0 j0Var = t2.j0.f70646a;
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new l() { // from class: qd0.g3
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C2890r3.L0((i0) obj);
                }
            };
            interfaceC3901q.w(objE);
        }
        o4.m mVarD = w.d(companion, false, (l) objE, 1, null);
        String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_detail_reviews, interfaceC3901q, 6);
        long jG = x.g(24);
        long jG2 = x.g(30);
        b6.m mVarB = ce0.c.b();
        C3423nc.o(strB, mVarD, ce0.a.u0(), null, jG, null, FontWeight.INSTANCE.b(), mVarB, 0L, null, null, jG2, 0, false, 0, 0, null, null, interfaceC3901q, 14180736, 48, 259880);
        C3156t4.b(l0.o(e3.r(x3.h(companion, 0.0f, 1, null), 0.0f, k00.a.g(16, interfaceC3901q, 6), 0.0f, 0.0f, 13, null), k00.a.g(16, interfaceC3901q, 6)), 0L, 0.0f, false, interfaceC3901q, 0, 14);
        o4.m mVarB2 = g5.d.b(x3.f(companion, 0.0f, 1, null), interfaceC3409md.getNestedScrollConnection(), null, 2, null);
        long jI = r1.INSTANCE.i();
        C3238b7.f(mVarB2, h4.m.e(-904655833, true, new p() { // from class: qd0.h3
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return C2890r3.M0(interfaceC3409md, str, c1876s1, aVar, num, rVar, z11, aVar2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }, interfaceC3901q, 54), null, null, null, 0, ce0.a.c(), jI, null, h4.m.e(-1510947524, true, new q() { // from class: qd0.i3
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C2890r3.U0(aVar3, list, list2, list3, str, lVar, lVar2, lVar3, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, interfaceC3901q, 54), interfaceC3901q, 819462192, 316);
        interfaceC3901q.y();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K1(String str, i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.b0(semantics, str);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L0(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.r(semantics);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L1(String str, final z30.a aVar, i0 clearAndSetSemantics) {
        s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        g0.b0(clearAndSetSemantics, str);
        g0.p0(clearAndSetSemantics, u5.l.INSTANCE.a());
        g0.x(clearAndSetSemantics, null, new z30.a() { // from class: qd0.z0
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(C2890r3.M1(aVar));
            }
        }, 1, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M0(InterfaceC3409md interfaceC3409md, final String str, final C1876s1 c1876s1, final z30.a aVar, final Integer num, final da0.r rVar, final boolean z11, final z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-904655833, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.AllReviewsBottomSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreenBottomSheets.kt:1208)");
            }
            C3096n1.f(null, C3036h1.f71954a.a(ce0.a.c(), ce0.a.c(), interfaceC3901q, 438, 0), interfaceC3409md, h4.m.e(-654001394, true, new p() { // from class: qd0.n3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2890r3.N0(str, c1876s1, aVar, num, rVar, z11, aVar2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 3072, 1);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean M1(z30.a aVar) {
        aVar.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r4v15, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final j0 N0(String str, final C1876s1 c1876s1, final z30.a aVar, Integer num, da0.r rVar, boolean z11, z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        m.Companion companion;
        j jVar;
        float f11;
        int i13;
        int i14;
        ?? r92;
        final String strB;
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-654001394, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.AllReviewsBottomSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreenBottomSheets.kt:1210)");
            }
            m.Companion companion2 = o4.m.INSTANCE;
            o4.m mVarH = x3.h(companion2, 0.0f, 1, null);
            j jVar2 = j.f70622a;
            j.m mVarK = jVar2.k();
            e.Companion companion3 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion3.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarH);
            g.Companion companion4 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion4.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion4.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
            C3970z5.g(interfaceC3901qC, companion4.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
            t2.j0 j0Var = t2.j0.f70646a;
            o4.m mVarR = e3.r(companion2, 0.0f, k00.a.g(16, interfaceC3901q, 6), 0.0f, 0.0f, 13, null);
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_search_placeholder, interfaceC3901q, 6);
            String str2 = str == null ? "" : str;
            boolean zG = interfaceC3901q.G(c1876s1);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: qd0.p0
                    @Override // z30.a
                    public final Object invoke() {
                        return C2890r3.O0(c1876s1);
                    }
                };
                interfaceC3901q.w(objE);
            }
            fe.p(mVarR, str2, false, false, false, 0L, strB2, true, (z30.a) objE, null, null, null, null, interfaceC3901q, 12607872, 0, 7720);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            if (str == null || x60.r.q0(str)) {
                i12 = 6;
                companion = companion2;
                jVar = jVar2;
                f11 = 0.0f;
                i13 = 16;
                interfaceC3901q2.Y(2076383786);
            } else {
                interfaceC3901q2.Y(2126415058);
                final n0 n0Var = new n0();
                n0Var.f45123a = s5.f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_search_bar_icon_delete, new Object[]{str}, interfaceC3901q2, 6);
                o4.m mVarR2 = e3.r(companion2, 0.0f, k00.a.g(16, interfaceC3901q2, 6), 0.0f, k00.a.g(8, interfaceC3901q2, 6), 5, null);
                Object objE2 = interfaceC3901q2.E();
                if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new l() { // from class: qd0.a1
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return C2890r3.P0((i0) obj);
                        }
                    };
                    interfaceC3901q2.w(objE2);
                }
                o4.m mVarP = e3.p(n2.j.c(x3.b(w.a(w.c(mVarR2, true, (l) objE2), new l() { // from class: qd0.l1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2890r3.Q0(n0Var, aVar, (i0) obj);
                    }
                }), 0.0f, k00.a.g(32, interfaceC3901q2, 6), 1, null), ce0.a.C0(), b3.g.c(i.j(360))), k00.a.g(16, interfaceC3901q2, 6), 0.0f, 2, null);
                InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar2.r(k00.a.g(8, interfaceC3901q2, 6)), companion3.i(), interfaceC3901q2, 48);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
                o4.m mVarE2 = o4.k.e(interfaceC3901q2, mVarP);
                z30.a<n5.g> aVarB2 = companion4.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB2);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion4.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
                C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
                C3970z5.g(interfaceC3901qC2, companion4.a());
                C3970z5.i(interfaceC3901qC2, mVarE2, companion4.e());
                u3 u3Var = u3.f70811a;
                jVar = jVar2;
                C3423nc.o(str, null, ce0.a.u0(), null, x.g(16), null, null, ce0.c.b(), 0L, null, null, x.g(20), 0, false, 0, 0, null, null, interfaceC3901q, 12607872, 48, 259946);
                interfaceC3901q2 = interfaceC3901q;
                companion = companion2;
                i12 = 6;
                i13 = 16;
                f11 = 0.0f;
                k1.c(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_inputfield_clear_inverted_16, interfaceC3901q2, 6), null, l0.l(companion, aVar), null, null, 0.0f, null, interfaceC3901q2, z4.c.f91912g | 48, R.styleable.AppCompatTheme_windowFixedHeightMajor);
                interfaceC3901q2.y();
            }
            interfaceC3901q2.R();
            o4.m mVarR3 = e3.r(x3.h(companion, f11, 1, null), 0.0f, k00.a.g(8, interfaceC3901q2, i12), 0.0f, k00.a.g(8, interfaceC3901q2, i12), 5, null);
            InterfaceC2455v0 interfaceC2455v0B2 = q3.b(jVar.h(), companion3.i(), interfaceC3901q2, 54);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q2.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901q2, mVarR3);
            z30.a<n5.g> aVarB3 = companion4.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB3);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0B2, companion4.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion4.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion4.c());
            C3970z5.g(interfaceC3901qC3, companion4.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion4.e());
            u3 u3Var2 = u3.f70811a;
            if (num != null && num.intValue() == 0) {
                interfaceC3901q2.Y(-1292082034);
            } else {
                interfaceC3901q2.Y(-1238134439);
                if (num != null) {
                    interfaceC3901q2.Y(-1238118412);
                    C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_total_count_label, new Object[]{num}, interfaceC3901q2, i12), null, ce0.a.u0(), null, x.g(i13), null, null, ce0.c.b(), 0L, null, null, x.g(20), 0, false, 0, 0, null, null, interfaceC3901q, 12607872, 48, 259946);
                    interfaceC3901q2 = interfaceC3901q;
                    interfaceC3901q2.R();
                    companion = companion;
                    r92 = 0;
                    i14 = 6;
                } else {
                    interfaceC3901q2.Y(-1237317651);
                    i14 = 6;
                    r92 = 0;
                    a4.a(x3.w(companion, k00.a.g(10, interfaceC3901q2, 6)), interfaceC3901q2, 0);
                    interfaceC3901q2.R();
                }
                String strB3 = s5.f.b(rVar.getDisplayTextResource(), interfaceC3901q2, r92);
                if (z11) {
                    interfaceC3901q2.Y(-1236796696);
                    strB = s5.f.c(nl.kruidvat.voordeelkaart.R.string.sort_by_accessibility, new Object[]{strB3}, interfaceC3901q2, i14);
                    interfaceC3901q2.R();
                } else {
                    interfaceC3901q2.Y(-1236410281);
                    strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_sort_default_label, interfaceC3901q2, i14);
                    interfaceC3901q2.R();
                }
                boolean zX = interfaceC3901q2.X(strB);
                Object objE3 = interfaceC3901q2.E();
                if (zX || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new l() { // from class: qd0.w1
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return C2890r3.S0(strB, (i0) obj);
                        }
                    };
                    interfaceC3901q2.w(objE3);
                }
                o4.m mVarC = w.c(companion, true, (l) objE3);
                InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion3.o(), r92);
                int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901q2, r92));
                InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901q2.t();
                o4.m mVarE4 = o4.k.e(interfaceC3901q2, mVarC);
                z30.a<n5.g> aVarB4 = companion4.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB4);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC4, interfaceC2455v0I, companion4.d());
                C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion4.f());
                C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion4.c());
                C3970z5.g(interfaceC3901qC4, companion4.a());
                C3970z5.i(interfaceC3901qC4, mVarE4, companion4.e());
                y yVar = y.f70889a;
                Object objE4 = interfaceC3901q2.E();
                if (objE4 == InterfaceC3901q.INSTANCE.a()) {
                    objE4 = new l() { // from class: qd0.h2
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return C2890r3.T0((i0) obj);
                        }
                    };
                    interfaceC3901q2.w(objE4);
                }
                o4.m mVarD = w.d(companion, r92, (l) objE4, 1, null);
                if (z11) {
                    interfaceC3901q2.Y(-1428696385);
                } else {
                    interfaceC3901q2.Y(-1428695632);
                    strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_sort_default_label, interfaceC3901q2, i14);
                }
                interfaceC3901q2.R();
                float fG = k00.a.g(16, interfaceC3901q2, i14);
                float fG2 = k00.a.g(36, interfaceC3901q2, i14);
                C3007e2.h(strB3, new TextStyle(ce0.a.u0(), x.g(16), FontWeight.INSTANCE.b(), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), mVarD, r1.INSTANCE.g(), 0L, ce0.a.j(), k00.a.g(1, interfaceC3901q2, i14), null, false, new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_sort_pdp, null, i.d(k00.a.g(24, interfaceC3901q2, i14)), null, 10, null), null, null, false, fG2, fG, 0.0f, null, 0, null, false, false, null, null, aVar2, interfaceC3901q, 199680, 0, 0, 8363408);
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.y();
            }
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 N1(String str, final z30.a aVar, i0 clearAndSetSemantics) {
        s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        g0.b0(clearAndSetSemantics, str);
        g0.p0(clearAndSetSemantics, u5.l.INSTANCE.a());
        g0.x(clearAndSetSemantics, null, new z30.a() { // from class: qd0.b1
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(C2890r3.O1(aVar));
            }
        }, 1, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 O0(C1876s1 c1876s1) {
        C1851m0.T(c1876s1, "reviews_search", null, null, 6, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O1(z30.a aVar) {
        aVar.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 P0(i0 semantics) {
        s.i(semantics, "$this$semantics");
        return j0.f45804a;
    }

    private static final boolean P1(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final j0 Q0(n0 n0Var, final z30.a aVar, i0 clearAndSetSemantics) {
        s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        g0.b0(clearAndSetSemantics, (String) n0Var.f45123a);
        g0.p0(clearAndSetSemantics, u5.l.INSTANCE.a());
        g0.x(clearAndSetSemantics, null, new z30.a() { // from class: qd0.d3
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(C2890r3.R0(aVar));
            }
        }, 1, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f40.g Q1(x60.k it) {
        s.i(it, "it");
        return it.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean R0(z30.a aVar) {
        aVar.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 R1(Review review, r0 LazyRow) {
        s.i(LazyRow, "$this$LazyRow");
        List<Review.Media> media = review.getMedia();
        LazyRow.c(media.size(), null, new d(c.f62959a, media), h4.m.c(802480018, true, new e(media)));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 S0(String str, i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.b0(semantics, str);
        g0.p0(semantics, u5.l.INSTANCE.a());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 S1(Review review, l30.s sVar, boolean z11, boolean z12, boolean z13, String str, z30.a aVar, z30.a aVar2, z30.a aVar3, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        G1(review, sVar, z11, z12, z13, str, aVar, aVar2, aVar3, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 T0(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.s(semantics);
        return j0.f45804a;
    }

    public static final void T1(final q<? super da0.q, ? super String, ? super String, j0> onReportCompleted, z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<j0> onDismiss = aVar;
        s.i(onReportCompleted, "onReportCompleted");
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(896965439);
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901qJ.G(onReportCompleted) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 32 : 16;
        }
        int i13 = i12;
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(896965439, i13, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.ReviewsReportBottomSheet (ProductDetailScreenBottomSheets.kt:154)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(da0.q.PROFANE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = C3886n5.e("", null, 2, null);
                interfaceC3901qJ.w(objE2);
            }
            final InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE2;
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                objE3 = C3886n5.e("", null, 2, null);
                interfaceC3901qJ.w(objE3);
            }
            final InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                objE4 = new l() { // from class: qd0.a2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C2890r3.r2((EnumC3523u7) obj));
                    }
                };
                interfaceC3901qJ.w(objE4);
            }
            C3493s7 c3493s7T = C3430o4.T(true, (l) objE4, interfaceC3901qJ, 54, 0);
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion.a()) {
                objE5 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE5);
            }
            final InterfaceC3848i2 interfaceC3848i24 = (InterfaceC3848i2) objE5;
            Object objE6 = interfaceC3901qJ.E();
            if (objE6 == companion.a()) {
                objE6 = new l() { // from class: qd0.b2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C2890r3.X1((EnumC3523u7) obj));
                    }
                };
                interfaceC3901qJ.w(objE6);
            }
            final C3493s7 c3493s7T2 = C3430o4.T(true, (l) objE6, interfaceC3901qJ, 54, 0);
            Object objE7 = interfaceC3901qJ.E();
            if (objE7 == companion.a()) {
                objE7 = r2.l.a();
                interfaceC3901qJ.w(objE7);
            }
            final r2.m mVar = (r2.m) objE7;
            final InterfaceC3928t5<Boolean> interfaceC3928t5A = r2.g.a(mVar, interfaceC3901qJ, 6);
            Object objE8 = interfaceC3901qJ.E();
            if (objE8 == companion.a()) {
                objE8 = r2.l.a();
                interfaceC3901qJ.w(objE8);
            }
            final r2.m mVar2 = (r2.m) objE8;
            final InterfaceC3928t5<Boolean> interfaceC3928t5A2 = r2.g.a(mVar2, interfaceC3901qJ, 6);
            Object objE9 = interfaceC3901qJ.E();
            if (objE9 == companion.a()) {
                objE9 = C3837g5.e(new z30.a() { // from class: qd0.c2
                    @Override // z30.a
                    public final Object invoke() {
                        return Boolean.valueOf(C2890r3.a2(interfaceC3848i22));
                    }
                });
                interfaceC3901qJ.w(objE9);
            }
            final InterfaceC3928t5 interfaceC3928t5 = (InterfaceC3928t5) objE9;
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(x3.f(o4.m.INSTANCE, 0.0f, 1, null), c3493s7T, s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close_icon, interfaceC3901qJ, 6), null, ce0.a.c(), 0L, null, null, 0L, 0.0f, true, 0.0f, false, null, null, aVar, null, null, null, null, h4.m.e(-1560768441, true, new r() { // from class: qd0.d2
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return C2890r3.d2(c3493s7T2, mVar2, onReportCompleted, interfaceC3848i2, interfaceC3848i24, mVar, interfaceC3848i22, interfaceC3928t5A, interfaceC3848i23, interfaceC3928t5A2, interfaceC3928t5, (o4.m) obj, (a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, (z4.c.f91912g << 6) | 24582, ((i13 << 12) & 458752) | 6, 6, 1014760);
            onDismiss = aVar;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: qd0.e2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2890r3.m2(onReportCompleted, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 U0(final m9.a aVar, final List list, final List list2, final List list3, final String str, final l lVar, final l lVar2, final l lVar3, h3 contentPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(contentPadding, "contentPadding");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(contentPadding) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1510947524, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.AllReviewsBottomSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreenBottomSheets.kt:1354)");
            }
            o4.m mVarF = x3.f(e3.l(o4.m.INSTANCE, contentPadding), 0.0f, 1, null);
            boolean zG = interfaceC3901q.G(aVar) | interfaceC3901q.G(list) | interfaceC3901q.G(list2) | interfaceC3901q.G(list3) | interfaceC3901q.X(str) | interfaceC3901q.X(lVar) | interfaceC3901q.X(lVar2) | interfaceC3901q.X(lVar3);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                l lVar4 = new l() { // from class: qd0.m3
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2890r3.V0(aVar, list, list2, list3, str, lVar, lVar2, lVar3, (r0) obj);
                    }
                };
                interfaceC3901q.w(lVar4);
                objE = lVar4;
            }
            v2.e.d(mVarF, null, null, false, null, null, null, false, null, (l) objE, interfaceC3901q, 0, 510);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final da0.q U1(InterfaceC3848i2<da0.q> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 V0(final m9.a aVar, final List list, final List list2, final List list3, final String str, final l lVar, final l lVar2, final l lVar3, r0 LazyColumn) {
        s.i(LazyColumn, "$this$LazyColumn");
        l9.w refresh = aVar.i().getRefresh();
        w.Loading loading = w.Loading.f46993b;
        if (s.e(refresh, loading)) {
            r0.g(LazyColumn, null, null, C2872o0.f62914a.v(), 3, null);
        } else if (aVar.g() == 0) {
            r0.g(LazyColumn, null, null, C2872o0.f62914a.x(), 3, null);
        } else {
            r0.i(LazyColumn, aVar.g(), null, null, h4.m.c(-634048350, true, new r() { // from class: qd0.s2
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return C2890r3.W0(aVar, list, list2, list3, str, lVar, lVar2, lVar3, (f) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }), 6, null);
            if (s.e(aVar.i().getAppend(), loading)) {
                r0.g(LazyColumn, null, null, C2872o0.f62914a.o(), 3, null);
            }
        }
        return j0.f45804a;
    }

    private static final boolean V1(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 W0(final m9.a aVar, List list, List list2, List list3, String str, final l lVar, final l lVar2, final l lVar3, v2.f items, final int i11, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        Review review;
        Review review2;
        Review review3;
        s.i(items, "$this$items");
        if ((i12 & 48) == 0) {
            i13 = i12 | (interfaceC3901q.d(i11) ? 32 : 16);
        } else {
            i13 = i12;
        }
        if (interfaceC3901q.q((i13 & 145) != 144, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-634048350, i13, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.AllReviewsBottomSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreenBottomSheets.kt:1400)");
            }
            PdpReviewUiModel pdpReviewUiModel = (PdpReviewUiModel) aVar.f(i11);
            Review review4 = pdpReviewUiModel != null ? pdpReviewUiModel.getReview() : null;
            if (review4 == null) {
                interfaceC3901q.Y(331922689);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(331922690);
                PdpReviewUiModel pdpReviewUiModel2 = (PdpReviewUiModel) aVar.f(i11);
                l30.s<Long, ChronoUnit> sVarA = pdpReviewUiModel2 != null ? pdpReviewUiModel2.a() : null;
                PdpReviewUiModel pdpReviewUiModel3 = (PdpReviewUiModel) aVar.f(i11);
                boolean zH0 = u.h0(list, (pdpReviewUiModel3 == null || (review3 = pdpReviewUiModel3.getReview()) == null) ? null : review3.getUgcId());
                PdpReviewUiModel pdpReviewUiModel4 = (PdpReviewUiModel) aVar.f(i11);
                boolean zH02 = u.h0(list2, (pdpReviewUiModel4 == null || (review2 = pdpReviewUiModel4.getReview()) == null) ? null : review2.getUgcId());
                PdpReviewUiModel pdpReviewUiModel5 = (PdpReviewUiModel) aVar.f(i11);
                boolean zH03 = u.h0(list3, (pdpReviewUiModel5 == null || (review = pdpReviewUiModel5.getReview()) == null) ? null : review.getUgcId());
                boolean zX = interfaceC3901q.X(lVar) | interfaceC3901q.G(aVar);
                int i14 = i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                boolean z11 = zX | (i14 == 32);
                Object objE = interfaceC3901q.E();
                if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: qd0.o3
                        @Override // z30.a
                        public final Object invoke() {
                            return C2890r3.X0(lVar, aVar, i11);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                z30.a aVar2 = (z30.a) objE;
                boolean zX2 = interfaceC3901q.X(lVar2) | interfaceC3901q.G(aVar) | (i14 == 32);
                Object objE2 = interfaceC3901q.E();
                if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: qd0.p3
                        @Override // z30.a
                        public final Object invoke() {
                            return C2890r3.Y0(lVar2, aVar, i11);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                z30.a aVar3 = (z30.a) objE2;
                boolean zX3 = interfaceC3901q.X(lVar3) | interfaceC3901q.G(aVar) | (i14 == 32);
                Object objE3 = interfaceC3901q.E();
                if (zX3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.a() { // from class: qd0.q3
                        @Override // z30.a
                        public final Object invoke() {
                            return C2890r3.Z0(lVar3, aVar, i11);
                        }
                    };
                    interfaceC3901q.w(objE3);
                }
                G1(review4, sVarA, zH0, zH02, zH03, str, aVar2, aVar3, (z30.a) objE3, interfaceC3901q, 0);
                C3156t4.b(e3.r(o4.m.INSTANCE, 0.0f, k00.a.g(16, interfaceC3901q, 6), 0.0f, k00.a.g(16, interfaceC3901q, 6), 5, null), 0L, 0.0f, false, interfaceC3901q, 0, 14);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final void W1(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 X0(l lVar, m9.a aVar, int i11) {
        Object objF = aVar.f(i11);
        s.f(objF);
        lVar.invoke(((PdpReviewUiModel) objF).getReview());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X1(EnumC3523u7 it) {
        s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Y0(l lVar, m9.a aVar, int i11) {
        Object objF = aVar.f(i11);
        s.f(objF);
        lVar.invoke(((PdpReviewUiModel) objF).getReview());
        return j0.f45804a;
    }

    private static final boolean Y1(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Z0(l lVar, m9.a aVar, int i11) {
        Object objF = aVar.f(i11);
        s.f(objF);
        lVar.invoke(((PdpReviewUiModel) objF).getReview());
        return j0.f45804a;
    }

    private static final boolean Z1(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 a1(String str, final l lVar, final C1876s1 c1876s1, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        final InterfaceC3848i2 interfaceC3848i2;
        s.i(composable, "$this$composable");
        s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-228840566, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.AllReviewsBottomSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreenBottomSheets.kt:1445)");
        }
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = C3886n5.e(str, null, 2, null);
            interfaceC3901q.w(objE);
        }
        InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE;
        m.Companion companion2 = o4.m.INSTANCE;
        o4.m mVarF = x3.f(companion2, 0.0f, 1, null);
        j jVar = j.f70622a;
        j.m mVarK = jVar.k();
        e.Companion companion3 = o4.e.INSTANCE;
        InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion3.k(), interfaceC3901q, 0);
        int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
        InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
        o4.m mVarE = o4.k.e(interfaceC3901q, mVarF);
        g.Companion companion4 = n5.g.INSTANCE;
        z30.a<n5.g> aVarB = companion4.b();
        if (interfaceC3901q.l() == null) {
            C3873m.d();
        }
        interfaceC3901q.J();
        if (interfaceC3901q.getInserting()) {
            interfaceC3901q.M(aVarB);
        } else {
            interfaceC3901q.u();
        }
        InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
        C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion4.d());
        C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
        C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
        C3970z5.g(interfaceC3901qC, companion4.a());
        C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
        t2.j0 j0Var = t2.j0.f70646a;
        String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_detail_reviews, interfaceC3901q, 6);
        long jG = x.g(24);
        long jG2 = x.g(30);
        C3423nc.o(strB, null, ce0.a.u0(), null, jG, null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, jG2, 0, false, 0, 0, null, null, interfaceC3901q, 14180736, 48, 259882);
        C3156t4.b(l0.o(e3.r(x3.h(companion2, 0.0f, 1, null), 0.0f, k00.a.g(16, interfaceC3901q, 6), 0.0f, 0.0f, 13, null), k00.a.g(16, interfaceC3901q, 6)), 0L, 0.0f, false, interfaceC3901q, 0, 14);
        o4.m mVarR = e3.r(companion2, 0.0f, k00.a.g(16, interfaceC3901q, 6), 0.0f, 0.0f, 13, null);
        InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.r(k00.a.g(8, interfaceC3901q, 6)), companion3.i(), interfaceC3901q, 48);
        int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
        InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
        o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarR);
        z30.a<n5.g> aVarB2 = companion4.b();
        if (interfaceC3901q.l() == null) {
            C3873m.d();
        }
        interfaceC3901q.J();
        if (interfaceC3901q.getInserting()) {
            interfaceC3901q.M(aVarB2);
        } else {
            interfaceC3901q.u();
        }
        InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
        C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion4.d());
        C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
        C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
        C3970z5.g(interfaceC3901qC2, companion4.a());
        C3970z5.i(interfaceC3901qC2, mVarE2, companion4.e());
        o4.m mVarE3 = t3.e(u3.f70811a, companion2, 1.0f, false, 2, null);
        String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_search_placeholder, interfaceC3901q, 6);
        String str2 = str == null ? "" : str;
        Object objE2 = interfaceC3901q.E();
        if (objE2 == companion.a()) {
            interfaceC3848i2 = interfaceC3848i22;
            objE2 = new l() { // from class: qd0.j3
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C2890r3.d1(interfaceC3848i2, (String) obj);
                }
            };
            interfaceC3901q.w(objE2);
        } else {
            interfaceC3848i2 = interfaceC3848i22;
        }
        l lVar2 = (l) objE2;
        boolean zX = interfaceC3901q.X(lVar) | interfaceC3901q.G(c1876s1);
        Object objE3 = interfaceC3901q.E();
        if (zX || objE3 == companion.a()) {
            objE3 = new l() { // from class: qd0.k3
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C2890r3.e1(lVar, c1876s1, (String) obj);
                }
            };
            interfaceC3901q.w(objE3);
        }
        fe.p(mVarE3, str2, true, false, false, 1000000L, strB2, false, null, null, lVar2, (l) objE3, null, interfaceC3901q, 221568, 6, 5000);
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        String strB1 = b1(interfaceC3848i2);
        if (strB1 == null || x60.r.q0(strB1)) {
            interfaceC3901q2.Y(867848210);
        } else {
            interfaceC3901q2.Y(935854677);
            String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_search_cancel, interfaceC3901q2, 6);
            boolean zG = interfaceC3901q2.G(c1876s1);
            Object objE4 = interfaceC3901q2.E();
            if (zG || objE4 == companion.a()) {
                objE4 = new z30.a() { // from class: qd0.l3
                    @Override // z30.a
                    public final Object invoke() {
                        return C2890r3.f1(c1876s1);
                    }
                };
                interfaceC3901q2.w(objE4);
            }
            C3423nc.o(strB3, l0.l(companion2, (z30.a) objE4), ce0.a.u0(), null, x.g(13), null, null, ce0.c.b(), 0L, null, null, x.g(16), 0, false, 0, 0, null, null, interfaceC3901q, 12607872, 48, 259944);
            interfaceC3901q2 = interfaceC3901q;
        }
        interfaceC3901q2.R();
        interfaceC3901q2.y();
        interfaceC3901q2.y();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a2(InterfaceC3848i2 interfaceC3848i2) {
        return !x60.r.q0(n2(interfaceC3848i2)) && Patterns.EMAIL_ADDRESS.matcher(n2(interfaceC3848i2)).matches();
    }

    private static final String b1(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final boolean b2(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    private static final void c1(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    private static final void c2(InterfaceC3848i2<da0.q> interfaceC3848i2, da0.q qVar) {
        interfaceC3848i2.setValue(qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d1(InterfaceC3848i2 interfaceC3848i2, String it) {
        s.i(it, "it");
        c1(interfaceC3848i2, it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d2(C3493s7 c3493s7, r2.m mVar, final q qVar, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3848i2 interfaceC3848i22, r2.m mVar2, final InterfaceC3848i2 interfaceC3848i23, InterfaceC3928t5 interfaceC3928t5, final InterfaceC3848i2 interfaceC3848i24, InterfaceC3928t5 interfaceC3928t52, InterfaceC3928t5 interfaceC3928t53, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        char c11;
        boolean z11;
        s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1560768441, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.ReviewsReportBottomSheet.<anonymous> (ProductDetailScreenBottomSheets.kt:193)");
            }
            o4.m mVarH = x3.h(modifier, 0.0f, 1, null);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarH);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            y yVar = y.f70889a;
            m.Companion companion3 = o4.m.INSTANCE;
            o4.m mVarP = e3.p(x3.h(companion3, 0.0f, 1, null), k00.a.g(16, interfaceC3901q, 6), 0.0f, 2, null);
            j jVar = j.f70622a;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(jVar.k(), companion.k(), interfaceC3901q, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarP);
            z30.a<n5.g> aVarB2 = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_report_title, interfaceC3901q, 6);
            long jG = x.g(24);
            long jG2 = x.g(30);
            b6.m mVarB = ce0.c.b();
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            int i13 = i12;
            C3423nc.o(strB, null, ce0.a.u0(), null, jG, null, companion4.b(), mVarB, 0L, null, null, jG2, 0, false, 0, 0, null, null, interfaceC3901q, 14180736, 48, 259882);
            C3156t4.b(e3.r(l0.o(companion3, k00.a.g(16, interfaceC3901q, 6)), 0.0f, k00.a.g(16, interfaceC3901q, 6), 0.0f, 0.0f, 13, null), 0L, 0.0f, false, interfaceC3901q, 0, 14);
            o4.m mVarI = v2.i(x3.h(companion3, 0.0f, 1, null), v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null);
            InterfaceC2455v0 interfaceC2455v0A2 = f0.a(jVar.k(), companion.k(), interfaceC3901q, 0);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901q, mVarI);
            z30.a<n5.g> aVarB3 = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB3);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0A2, companion2.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion2.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion2.c());
            C3970z5.g(interfaceC3901qC3, companion2.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion2.e());
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_report_reason_title_label, interfaceC3901q, 6), e3.r(companion3, 0.0f, k00.a.g(24, interfaceC3901q, 6), 0.0f, 0.0f, 13, null), ce0.a.u0(), null, x.g(21), null, companion4.b(), ce0.c.b(), 0L, null, null, x.g(24), 0, false, 0, 0, null, null, interfaceC3901q, 14180736, 48, 259880);
            String strB2 = s5.f.b(U1(interfaceC3848i2).getDisplayTextResource(), interfaceC3901q, 0);
            TextStyle textStyle = new TextStyle(ce0.a.u0(), x.g(16), null, null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646108, null);
            o4.m mVarR = e3.r(x3.h(companion3, 0.0f, 1, null), 0.0f, k00.a.g(8, interfaceC3901q, 6), 0.0f, 0.0f, 13, null);
            r1.Companion companion5 = r1.INSTANCE;
            long jG3 = companion5.g();
            long j11 = ce0.a.j();
            float fG = k00.a.g(1, interfaceC3901q, 6);
            float fG2 = k00.a.g(8, interfaceC3901q, 6);
            AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_right, null, i.d(k00.a.g(16, interfaceC3901q, 6)), null, 10, null);
            j.f fVarH = jVar.h();
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion6 = InterfaceC3901q.INSTANCE;
            if (objE == companion6.a()) {
                objE = new z30.a() { // from class: qd0.v2
                    @Override // z30.a
                    public final Object invoke() {
                        return C2890r3.e2(interfaceC3848i22);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3007e2.h(strB2, textStyle, mVarR, jG3, 0L, j11, fG, null, false, accessibleIconParams, null, null, false, 0.0f, 0.0f, fG2, fVarH, 0, null, false, false, null, null, (z30.a) objE, interfaceC3901q, 199680, 1572864, 3072, 8289680);
            InterfaceC2455v0 interfaceC2455v0A3 = f0.a(jVar.k(), companion.k(), interfaceC3901q, 0);
            int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901q.t();
            o4.m mVarE4 = o4.k.e(interfaceC3901q, companion3);
            z30.a<n5.g> aVarB4 = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB4);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC4, interfaceC2455v0A3, companion2.d());
            C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion2.f());
            C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion2.c());
            C3970z5.g(interfaceC3901qC4, companion2.a());
            C3970z5.i(interfaceC3901qC4, mVarE4, companion2.e());
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_report_email_title, interfaceC3901q, 6), e3.r(companion3, 0.0f, k00.a.g(24, interfaceC3901q, 6), 0.0f, 0.0f, 13, null), ce0.a.u0(), null, x.g(21), null, companion4.b(), ce0.c.b(), 0L, null, null, x.g(24), 0, false, 0, 0, null, null, interfaceC3901q, 14180736, 48, 259880);
            String strN2 = n2(interfaceC3848i23);
            float f11 = 8;
            o4.m mVarG = n2.p.g(e3.r(x3.h(companion3, 0.0f, 1, null), 0.0f, k00.a.g(8, interfaceC3901q, 6), 0.0f, 0.0f, 13, null), n2.y.a(k00.a.g(1, interfaceC3901q, 6), Y1(interfaceC3928t5) ? ce0.a.u0() : ce0.a.j()), b3.g.c(i.j(f11)));
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, null, a0.INSTANCE.c(), t.INSTANCE.d(), null, null, null, R.styleable.AppCompatTheme_tooltipFrameBackground, null);
            C3482rb c3482rb = C3482rb.f79227a;
            long jG4 = companion5.g();
            long jU0 = ce0.a.u0();
            long jV0 = ce0.a.v0();
            long jG5 = companion5.g();
            long jU02 = ce0.a.u0();
            long jU03 = ce0.a.u0();
            C3437ob c3437obH = c3482rb.h(jU02, jU0, ce0.a.u0(), 0L, jG5, jG4, companion5.g(), 0L, ce0.a.I(), 0L, null, companion5.g(), companion5.g(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, jU03, jV0, ce0.a.v0(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, interfaceC3901q, 102457782, 432, 918552576, 0, 3072, 1207953032, 4095);
            RoundedCornerShape roundedCornerShapeC = b3.g.c(i.j(f11));
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion6.a()) {
                objE2 = new l() { // from class: qd0.w2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2890r3.f2(interfaceC3848i23, (String) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            C2872o0 c2872o0 = C2872o0.f62914a;
            C3540vb.d(strN2, (l) objE2, mVarG, false, false, null, null, c2872o0.r(), null, null, null, null, null, false, null, keyboardOptions, null, true, 4, 4, mVar2, roundedCornerShapeC, c3437obH, interfaceC3901q, 12582960, 918749184, 6, 98168);
            interfaceC3901q.y();
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_report_comment_title, interfaceC3901q, 6), e3.r(companion3, 0.0f, k00.a.g(24, interfaceC3901q, 6), 0.0f, 0.0f, 13, null), ce0.a.u0(), null, x.g(21), null, companion4.b(), ce0.c.b(), 0L, null, null, x.g(24), 0, false, 0, 0, null, null, interfaceC3901q, 14180736, 48, 259880);
            String strP2 = p2(interfaceC3848i24);
            o4.m mVarG2 = n2.p.g(x3.h(e3.r(companion3, 0.0f, k00.a.g(8, interfaceC3901q, 6), 0.0f, 0.0f, 13, null), 0.0f, 1, null), n2.y.a(k00.a.g(1, interfaceC3901q, 6), Z1(interfaceC3928t52) ? ce0.a.u0() : ce0.a.j()), b3.g.c(i.j(f11)));
            RoundedCornerShape roundedCornerShapeC2 = b3.g.c(i.j(f11));
            long jG6 = companion5.g();
            long jU04 = ce0.a.u0();
            long jV02 = ce0.a.v0();
            long jG7 = companion5.g();
            long jU05 = ce0.a.u0();
            long jU06 = ce0.a.u0();
            C3437ob c3437obH2 = c3482rb.h(jU05, jU04, ce0.a.u0(), 0L, jG7, jG6, companion5.g(), 0L, ce0.a.I(), 0L, null, companion5.g(), companion5.g(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, jU06, jV02, ce0.a.v0(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, interfaceC3901q, 102457782, 432, 918552576, 0, 3072, 1207953032, 4095);
            TextStyle textStyle2 = new TextStyle(ce0.a.u0(), x.g(16), null, null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646108, null);
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion6.a()) {
                objE3 = new l() { // from class: qd0.x2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2890r3.g2(interfaceC3848i24, (String) obj);
                    }
                };
                interfaceC3901q.w(objE3);
            }
            C3540vb.d(strP2, (l) objE3, mVarG2, false, false, textStyle2, null, c2872o0.s(), null, null, null, null, null, false, null, null, null, false, 4, 4, mVar, roundedCornerShapeC2, c3437obH2, interfaceC3901q, 12582960, 905969664, 6, 261976);
            String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_report_confirm_label, interfaceC3901q, 6);
            TextStyle textStyle3 = new TextStyle(companion5.i(), x.g(21), companion4.b(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null);
            boolean zB2 = b2(interfaceC3928t53);
            o4.m mVarH2 = x3.h(e3.r(companion3, 0.0f, k00.a.g(48, interfaceC3901q, 6), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
            boolean zX = interfaceC3901q.X(qVar);
            int i14 = i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            boolean z12 = zX | (i14 == 32);
            Object objE4 = interfaceC3901q.E();
            if (z12 || objE4 == companion6.a()) {
                c11 = '\b';
                z11 = false;
                z30.a aVar2 = new z30.a() { // from class: qd0.y2
                    @Override // z30.a
                    public final Object invoke() {
                        return C2890r3.h2(qVar, aVar, interfaceC3848i2, interfaceC3848i23, interfaceC3848i24);
                    }
                };
                interfaceC3901q.w(aVar2);
                objE4 = aVar2;
            } else {
                c11 = '\b';
                z11 = false;
            }
            C3007e2.h(strB3, textStyle3, mVarH2, 0L, 0L, 0L, 0.0f, null, zB2, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE4, interfaceC3901q, 0, 0, 0, 8388344);
            String strB4 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_report_cancel_label, interfaceC3901q, 6);
            o4.m mVarH3 = x3.h(e3.r(companion3, 0.0f, k00.a.g(8, interfaceC3901q, 6), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
            boolean z13 = i14 == 32 ? true : z11;
            Object objE5 = interfaceC3901q.E();
            if (z13 || objE5 == companion6.a()) {
                objE5 = new z30.a() { // from class: qd0.z2
                    @Override // z30.a
                    public final Object invoke() {
                        return C2890r3.i2(aVar);
                    }
                };
                interfaceC3901q.w(objE5);
            }
            C3067k2.b(strB4, mVarH3, null, 0L, 0L, false, 0.0f, 0.0f, (z30.a) objE5, interfaceC3901q, 0, 252);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            interfaceC3901q2.y();
            if (V1(interfaceC3848i22)) {
                interfaceC3901q2.Y(1771384911);
                long jC = ce0.a.c();
                z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close_icon, interfaceC3901q2, 6);
                o4.m mVarH4 = x3.h(companion3, 0.0f, 1, null);
                Object objE6 = interfaceC3901q2.E();
                if (objE6 == companion6.a()) {
                    objE6 = new z30.a() { // from class: qd0.a3
                        @Override // z30.a
                        public final Object invoke() {
                            return C2890r3.j2(interfaceC3848i22);
                        }
                    };
                    interfaceC3901q2.w(objE6);
                }
                a9.p(mVarH4, c3493s7, cVarC, null, jC, 0L, null, null, 0L, 0.0f, true, 0.0f, false, null, null, (z30.a) objE6, null, null, null, null, h4.m.e(304844886, true, new r() { // from class: qd0.b3
                    @Override // z30.r
                    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                        return C2890r3.k2(interfaceC3848i2, (o4.m) obj, (a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                    }
                }, interfaceC3901q2, 54), interfaceC3901q, (z4.c.f91912g << 6) | 24582, 196614, 6, 1014760);
                interfaceC3901q2 = interfaceC3901q;
            } else {
                interfaceC3901q2.Y(1752179295);
            }
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e1(l lVar, C1876s1 c1876s1, String it) {
        s.i(it, "it");
        if (!x60.r.q0(it)) {
            lVar.invoke(it);
            c1876s1.V();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e2(InterfaceC3848i2 interfaceC3848i2) {
        W1(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f1(C1876s1 c1876s1) {
        c1876s1.V();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f2(InterfaceC3848i2 interfaceC3848i2, String string) {
        s.i(string, "string");
        o2(interfaceC3848i2, string);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g1(c.a.C0942c c0942c, l lVar) {
        if (c0942c != null) {
            lVar.invoke(c0942c);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g2(InterfaceC3848i2 interfaceC3848i2, String it) {
        s.i(it, "it");
        q2(interfaceC3848i2, it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h1(Integer num, m9.a aVar, String str, List list, List list2, List list3, c.a.C0942c c0942c, da0.r rVar, boolean z11, z30.a aVar2, l lVar, l lVar2, l lVar3, l lVar4, z30.a aVar3, l lVar5, z30.a aVar4, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        C0(num, aVar, str, list, list2, list3, c0942c, rVar, z11, aVar2, lVar, lVar2, lVar3, lVar4, aVar3, lVar5, aVar4, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h2(q qVar, z30.a aVar, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, InterfaceC3848i2 interfaceC3848i23) {
        qVar.invoke(U1(interfaceC3848i2), n2(interfaceC3848i22), p2(interfaceC3848i23));
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    public static final void i1(z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<j0> onDismiss = aVar;
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(936864411);
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901qJ.G(onDismiss) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(936864411, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.FastlaneBottomSheet (ProductDetailScreenBottomSheets.kt:625)");
            }
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: qd0.h1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C2890r3.j1((EnumC3523u7) obj));
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(x3.h(o4.m.INSTANCE, 0.0f, 1, null), C3430o4.T(true, (l) objE, interfaceC3901qJ, 54, 0), s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close_icon, interfaceC3901qJ, 6), null, ce0.a.c(), 0L, null, null, 0L, 0.0f, true, 0.0f, false, null, null, aVar, null, null, null, null, C2872o0.f62914a.q(), interfaceC3901q2, (z4.c.f91912g << 6) | 24582, ((i12 << 15) & 458752) | 6, 6, 1014760);
            onDismiss = aVar;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: qd0.i1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2890r3.k1(onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i2(z30.a aVar) {
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j1(EnumC3523u7 it) {
        s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j2(InterfaceC3848i2 interfaceC3848i2) {
        W1(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k1(z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        i1(aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k2(final InterfaceC3848i2 interfaceC3848i2, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(modifier, "modifier");
        int i12 = (i11 & 6) == 0 ? i11 | (interfaceC3901q.X(modifier) ? 4 : 2) : i11;
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(304844886, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.ReviewsReportBottomSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductDetailScreenBottomSheets.kt:419)");
            }
            j jVar = j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, modifier);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_report_reason_inner_title_label, interfaceC3901q, 6);
            m.Companion companion3 = o4.m.INSTANCE;
            int i13 = 16;
            int i14 = i12;
            int i15 = 1;
            C3423nc.o(strB, e3.p(companion3, k00.a.g(16, interfaceC3901q, 6), 0.0f, 2, null), ce0.a.u0(), null, x.g(21), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, x.g(24), 0, false, 0, 0, null, null, interfaceC3901q, 14180736, 48, 259880);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            Object obj = null;
            float f11 = 0.0f;
            o4.m mVarI = v2.i(x3.h(companion3, 0.0f, 1, null), v2.d(0, interfaceC3901q2, 0, 1), false, null, false, 14, null);
            InterfaceC2455v0 interfaceC2455v0A2 = f0.a(jVar.k(), companion.k(), interfaceC3901q2, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q2, mVarI);
            z30.a<n5.g> aVarB2 = companion2.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB2);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A2, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            interfaceC3901q2.Y(520023809);
            for (final da0.q qVar : da0.q.d()) {
                String strB2 = s5.f.b(qVar.getDisplayTextResource(), interfaceC3901q2, 0);
                TextStyle textStyle = new TextStyle(ce0.a.u0(), x.g(i13), null, null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646108, null);
                o4.m mVarH = x3.h(o4.m.INSTANCE, f11, i15, obj);
                r1.Companion companion4 = r1.INSTANCE;
                Object obj2 = obj;
                long jG = companion4.g();
                float f12 = 0;
                float fJ = i.j(f12);
                long jG2 = companion4.g();
                float fJ2 = i.j(f12);
                int i16 = i13;
                float fG = k00.a.g(i16, interfaceC3901q2, 6);
                j.e eVarJ = j.f70622a.j();
                boolean zD = interfaceC3901q2.d(qVar.ordinal()) | ((i14 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
                Object objE = interfaceC3901q2.E();
                if (zD || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: qd0.c3
                        @Override // z30.a
                        public final Object invoke() {
                            return C2890r3.l2(qVar, aVar, interfaceC3848i2);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                C3007e2.h(strB2, textStyle, mVarH, jG, 0L, jG2, fJ2, null, false, null, null, null, false, 0.0f, fG, fJ, eVarJ, 0, null, false, false, null, null, (z30.a) objE, interfaceC3901q, 1772928, 1769472, 0, 8273808);
                interfaceC3901q2 = interfaceC3901q;
                C3156t4.b(null, 0L, 0.0f, false, interfaceC3901q2, 0, 15);
                obj = obj2;
                i13 = i16;
                f11 = f11;
                i15 = 1;
            }
            interfaceC3901q.R();
            interfaceC3901q.y();
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public static final void l1(final z30.a<j0> onLogin, z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<j0> onDismiss = aVar;
        s.i(onLogin, "onLogin");
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1423060630);
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901qJ.G(onLogin) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1423060630, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.GuestNotifyBottomSheet (ProductDetailScreenBottomSheets.kt:982)");
            }
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: qd0.s1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C2890r3.m1((EnumC3523u7) obj));
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(x3.h(o4.m.INSTANCE, 0.0f, 1, null), C3430o4.T(true, (l) objE, interfaceC3901qJ, 54, 0), s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close_icon, interfaceC3901qJ, 6), null, ce0.a.c(), 0L, null, null, 0L, 0.0f, true, 0.0f, false, null, null, aVar, null, null, null, null, h4.m.e(1832478834, true, new r() { // from class: qd0.t1
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return C2890r3.n1(onLogin, (o4.m) obj, (a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, (z4.c.f91912g << 6) | 24582, ((i12 << 12) & 458752) | 6, 6, 1014760);
            onDismiss = aVar;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: qd0.u1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2890r3.q1(onLogin, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l2(da0.q qVar, z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        c2(interfaceC3848i2, qVar);
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m1(EnumC3523u7 it) {
        s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m2(q qVar, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        T1(qVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n1(final z30.a aVar, o4.m modifier, final z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar2) ? 32 : 16;
        }
        int i13 = i12;
        if (interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1832478834, i13, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.GuestNotifyBottomSheet.<anonymous> (ProductDetailScreenBottomSheets.kt:997)");
            }
            float f11 = 16;
            o4.m mVarP = e3.p(x3.h(modifier, 0.0f, 1, null), i.j(f11), 0.0f, 2, null);
            j.m mVarK = j.f70622a.k();
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarP);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion3 = o4.m.INSTANCE;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_notification_on, interfaceC3901q, 6), null, x3.r(companion3, i.j(56)), ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3504, 0);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.guest_notify_sheet_title, interfaceC3901q, 6);
            o4.m mVarR = e3.r(companion3, 0.0f, i.j(f11), 0.0f, 0.0f, 13, null);
            long jG = x.g(24);
            long jG2 = x.g(30);
            b6.m mVarB = ce0.c.b();
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            C3423nc.o(strB, mVarR, ce0.a.u0(), null, jG, null, companion4.b(), mVarB, 0L, null, null, jG2, 0, false, 0, 0, null, null, interfaceC3901q, 14180784, 48, 259880);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.guest_notify_sheet_description, interfaceC3901q, 6), e3.r(companion3, 0.0f, i.j(8), 0.0f, 0.0f, 13, null), ce0.a.u0(), null, x.g(16), null, null, ce0.c.b(), 0L, null, null, x.g(20), 0, false, 0, 0, null, null, interfaceC3901q, 12607920, 48, 259944);
            o4.m mVarC = j0Var.c(x3.i(e3.r(companion3, 0.0f, i.j(f11), 0.0f, 0.0f, 13, null), i.j(48)), companion.g());
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.login_button_text, interfaceC3901q, 6);
            long jG3 = x.g(21);
            long jG4 = x.g(24);
            b6.m mVarA = ce0.c.a();
            FontWeight fontWeightB = companion4.b();
            r1.Companion companion5 = r1.INSTANCE;
            TextStyle textStyle = new TextStyle(companion5.i(), jG3, fontWeightB, null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG4, null, null, null, 0, 0, null, 16646104, null);
            boolean zX = interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: qd0.q2
                    @Override // z30.a
                    public final Object invoke() {
                        return C2890r3.o1(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3007e2.h(strB2, textStyle, mVarC, 0L, 0L, 0L, 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE, interfaceC3901q, 805306368, 0, 0, 8388088);
            String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.login_button_abort, interfaceC3901q, 6);
            TextStyle textStyle2 = new TextStyle(ce0.a.s(), x.g(21), null, null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646108, null);
            long jG5 = companion5.g();
            o4.m mVarH = x3.h(companion3, 0.0f, 1, null);
            boolean z11 = (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE2 = interfaceC3901q.E();
            if (z11 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: qd0.r2
                    @Override // z30.a
                    public final Object invoke() {
                        return C2890r3.p1(aVar2);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            C3007e2.h(strB3, textStyle2, mVarH, jG5, 0L, 0L, 0.0f, null, false, null, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE2, interfaceC3901q, 3456, 0, 0, 8388592);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final String n2(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o1(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    private static final void o2(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p1(z30.a aVar) {
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    private static final String p2(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q1(z30.a aVar, z30.a aVar2, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        l1(aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    private static final void q2(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    public static final void r1(final int i11, z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i12) {
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<j0> onDismiss = aVar;
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1582332377);
        if ((i12 & 6) == 0) {
            i13 = i12 | (interfaceC3901qJ.d(i11) ? 4 : 2);
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(onDismiss) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1582332377, i13, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.InsufficientLoyaltyPointBottomSheet (ProductDetailScreenBottomSheets.kt:689)");
            }
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: qd0.e1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C2890r3.s1((EnumC3523u7) obj));
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(x3.h(o4.m.INSTANCE, 0.0f, 1, null), C3430o4.T(true, (l) objE, interfaceC3901qJ, 54, 0), s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close_icon, interfaceC3901qJ, 6), null, ce0.a.c(), 0L, null, null, 0L, 0.0f, true, 0.0f, false, null, null, aVar, null, null, null, null, h4.m.e(1516661201, true, new r() { // from class: qd0.f1
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return C2890r3.t1(i11, (o4.m) obj, (a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, (z4.c.f91912g << 6) | 24582, ((i13 << 12) & 458752) | 6, 6, 1014760);
            onDismiss = aVar;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: qd0.g1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2890r3.v1(i11, onDismiss, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r2(EnumC3523u7 it) {
        s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s1(EnumC3523u7 it) {
        s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    public static final void s2(final da0.r currentSorting, final l<? super da0.r, j0> onChosenSorting, z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<j0> onDismiss = aVar;
        s.i(currentSorting, "currentSorting");
        s.i(onChosenSorting, "onChosenSorting");
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-988425305);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.d(currentSorting.ordinal()) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onChosenSorting) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-988425305, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.ReviewsSortingBottomSheet (ProductDetailScreenBottomSheets.kt:476)");
            }
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: qd0.n1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C2890r3.t2((EnumC3523u7) obj));
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(x3.h(o4.m.INSTANCE, 0.0f, 1, null), C3430o4.T(true, (l) objE, interfaceC3901qJ, 54, 0), s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close_icon, interfaceC3901qJ, 6), null, ce0.a.c(), 0L, null, null, 0L, 0.0f, true, 0.0f, false, null, null, aVar, null, null, null, null, h4.m.e(727330207, true, new r() { // from class: qd0.o1
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return C2890r3.u2(currentSorting, onChosenSorting, (o4.m) obj, (a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, (z4.c.f91912g << 6) | 24582, ((i12 << 9) & 458752) | 6, 6, 1014760);
            onDismiss = aVar;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: qd0.p1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2890r3.x2(currentSorting, onChosenSorting, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t1(int i11, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        s.i(modifier, "modifier");
        if ((i12 & 6) == 0) {
            i13 = i12 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        int i14 = i13;
        if (interfaceC3901q.q((i14 & 147) != 146, i14 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1516661201, i14, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.InsufficientLoyaltyPointBottomSheet.<anonymous> (ProductDetailScreenBottomSheets.kt:704)");
            }
            float f11 = 16;
            o4.m mVarP = e3.p(x3.h(modifier, 0.0f, 1, null), i.j(f11), 0.0f, 2, null);
            j jVar = j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarP);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion3 = o4.m.INSTANCE;
            o4.m mVarO = l0.o(companion3, i.j(f11));
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.j(), companion.i(), interfaceC3901q, 48);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarO);
            z30.a<n5.g> aVarB2 = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            o4.m mVarE3 = t3.e(u3.f70811a, companion3, 1.0f, false, 2, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q.t();
            o4.m mVarE4 = o4.k.e(interfaceC3901q, mVarE3);
            z30.a<n5.g> aVarB3 = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB3);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion2.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion2.c());
            C3970z5.g(interfaceC3901qC3, companion2.a());
            C3970z5.i(interfaceC3901qC3, mVarE4, companion2.e());
            y yVar = y.f70889a;
            o4.m mVarA = o4.t.a(e3.r(x3.A(companion3, null, false, 3, null), i.j(f11), 0.0f, i.j(f11), 0.0f, 10, null), 1.0f);
            float f12 = 24;
            RoundedCornerShape roundedCornerShapeC = b3.g.c(i.j(f12));
            C3571y0 c3571y0 = C3571y0.f79730a;
            float f13 = 8;
            float fJ = i.j(f13);
            int i15 = C3571y0.f79731b;
            C3232b1.b(mVarA, roundedCornerShapeC, c3571y0.b(ce0.a.c(), 0L, 0L, 0L, interfaceC3901q, (i15 << 12) | 6, 14), c3571y0.c(fJ, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, interfaceC3901q, (i15 << 18) | 6, 62), null, C2872o0.f62914a.u(), interfaceC3901q, 196614, 16);
            o4.m mVarA2 = o4.t.a(e3.r(yVar.j(s4.t.a(companion3, 195.0f), companion.f()), 0.0f, i.j(50), 0.0f, 0.0f, 13, null), 2.0f);
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_speech, interfaceC3901q, 6);
            int i16 = z4.c.f91912g;
            k1.c(cVarC, "speech", mVarA2, null, null, 0.0f, null, interfaceC3901q, i16 | 48, R.styleable.AppCompatTheme_windowFixedHeightMajor);
            interfaceC3901q.y();
            k1.c(s5.d.c(2131165780, interfaceC3901q, 6), null, null, null, null, 0.0f, null, interfaceC3901q, i16 | 48, R.styleable.AppCompatTheme_windowMinWidthMajor);
            interfaceC3901q.y();
            float f14 = i11 > 300 ? 300 + (((int) ((i11 - 301.0f) / 400.0f)) * 400.0f) : 0.0f;
            List listQ = u.q(new Step(0 + f14), new Step((f14 == 0.0f ? 50.0f : 100.0f) + f14), new Step((f14 != 0.0f ? 200.0f : 100.0f) + f14), new Step((f14 != 0.0f ? 300.0f : 200.0f) + f14), new Step(f14 + (f14 == 0.0f ? 300.0f : 400.0f)));
            float f15 = 20;
            o4.m mVarN = e3.n(n2.j.c(e3.r(companion3, 0.0f, i.j(f15), 0.0f, 0.0f, 13, null), ce0.a.X(), b3.g.c(i.j(f11))), i.j(f11));
            InterfaceC2455v0 interfaceC2455v0A2 = f0.a(jVar.k(), companion.k(), interfaceC3901q, 0);
            int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901q.t();
            o4.m mVarE5 = o4.k.e(interfaceC3901q, mVarN);
            z30.a<n5.g> aVarB4 = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB4);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC4, interfaceC2455v0A2, companion2.d());
            C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion2.f());
            C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion2.c());
            C3970z5.g(interfaceC3901qC4, companion2.a());
            C3970z5.i(interfaceC3901qC4, mVarE5, companion2.e());
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.insufficient_loyalty_point_sheet_point_balance, interfaceC3901q, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), null, null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646108, null), interfaceC3901q, 0, 0, 131070);
            String strValueOf = String.valueOf(i11);
            long jG = x.g(32);
            long jG2 = x.g(40);
            b6.m mVarA3 = ce0.c.a();
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            oa.r(null, strValueOf, new TextStyle(ce0.a.u0(), jG, companion4.c(), null, null, mVarA3, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), new TextStyle(ce0.a.u0(), x.g(16), companion4.b(), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 1);
            j1.d(e3.r(companion3, 0.0f, i.j(f15), 0.0f, 0.0f, 13, null), i11, listQ, false, interfaceC3901q, 6, 8);
            interfaceC3901q.y();
            o4.m mVarR = e3.r(companion3, 0.0f, i.j(f12), 0.0f, 0.0f, 13, null);
            InterfaceC2455v0 interfaceC2455v0B2 = q3.b(jVar.r(i.j(f13)), companion.l(), interfaceC3901q, 6);
            int iHashCode5 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T5 = interfaceC3901q.t();
            o4.m mVarE6 = o4.k.e(interfaceC3901q, mVarR);
            z30.a<n5.g> aVarB5 = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB5);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC5 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC5, interfaceC2455v0B2, companion2.d());
            C3970z5.i(interfaceC3901qC5, interfaceC3888o0T5, companion2.f());
            C3970z5.d(interfaceC3901qC5, Integer.valueOf(iHashCode5), companion2.c());
            C3970z5.g(interfaceC3901qC5, companion2.a());
            C3970z5.i(interfaceC3901qC5, mVarE6, companion2.e());
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_tip, interfaceC3901q, 6), null, null, ce0.a.B(), interfaceC3901q, i16 | 3120, 4);
            InterfaceC2455v0 interfaceC2455v0A3 = f0.a(jVar.k(), companion.k(), interfaceC3901q, 0);
            int iHashCode6 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T6 = interfaceC3901q.t();
            o4.m mVarE7 = o4.k.e(interfaceC3901q, companion3);
            z30.a<n5.g> aVarB6 = companion2.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB6);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC6 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC6, interfaceC2455v0A3, companion2.d());
            C3970z5.i(interfaceC3901qC6, interfaceC3888o0T6, companion2.f());
            C3970z5.d(interfaceC3901qC6, Integer.valueOf(iHashCode6), companion2.c());
            C3970z5.g(interfaceC3901qC6, companion2.a());
            C3970z5.i(interfaceC3901qC6, mVarE7, companion2.e());
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.insufficient_loyalty_point_sheet_tip_title, interfaceC3901q, 6), null, ce0.a.u0(), null, x.g(16), null, companion4.b(), ce0.c.b(), 0L, null, null, x.g(20), 0, false, 0, 0, null, null, interfaceC3901q, 14180736, 48, 259882);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.insufficient_loyalty_point_sheet_tip_message, interfaceC3901q, 6), null, ce0.a.u0(), null, x.g(16), null, null, ce0.c.b(), 0L, null, null, x.g(20), 0, false, 0, 0, null, null, interfaceC3901q, 12607872, 48, 259946);
            interfaceC3901q.y();
            interfaceC3901q.y();
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.button_ok, interfaceC3901q, 6);
            o4.m mVarR2 = e3.r(x3.h(companion3, 0.0f, 1, null), 0.0f, i.j(f12), 0.0f, 0.0f, 13, null);
            float fJ2 = i.j(1);
            boolean z11 = (i14 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: qd0.p2
                    @Override // z30.a
                    public final Object invoke() {
                        return C2890r3.u1(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3047i2.b(strB, mVarR2, null, false, null, false, 0.0f, 0.0f, 0.0f, fJ2, (z30.a) objE, interfaceC3901q, 805306416, 0, 508);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t2(EnumC3523u7 it) {
        s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u1(z30.a aVar) {
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u2(da0.r rVar, final l lVar, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(modifier, "modifier");
        int i12 = (i11 & 6) == 0 ? i11 | (interfaceC3901q.X(modifier) ? 4 : 2) : i11;
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(727330207, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.ReviewsSortingBottomSheet.<anonymous> (ProductDetailScreenBottomSheets.kt:491)");
            }
            o4.m mVarP = e3.p(x3.h(modifier, 0.0f, 1, null), k00.a.g(16, interfaceC3901q, 6), 0.0f, 2, null);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarP);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion2 = o4.m.INSTANCE;
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: qd0.j2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2890r3.v2((i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            o4.m mVarD = u5.w.d(companion2, false, (l) objE, 1, null);
            int i13 = i12;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.pdp_reviews_sort_default_label, interfaceC3901q, 6), mVarD, ce0.a.u0(), null, x.g(24), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, x.g(30), 0, false, 0, 0, null, null, interfaceC3901q, 14180736, 48, 259880);
            interfaceC3901q.Y(-852306041);
            r30.a<da0.r> aVarD = da0.r.d();
            ArrayList arrayList = new ArrayList(u.y(aVarD, 10));
            for (da0.r rVar2 : aVarD) {
                arrayList.add(new GroupOption(rVar2, s5.f.b(rVar2.getDisplayTextResource(), interfaceC3901q, 0), null, null, null, null, null, null, 252, null));
            }
            interfaceC3901q.R();
            GroupOption groupOption = new GroupOption(rVar, s5.f.b(rVar.getDisplayTextResource(), interfaceC3901q, 0), null, null, null, null, null, null, 252, null);
            C3387l6 c3387l6B = C3402m6.f78674a.b(ce0.a.J0(), 0L, 0L, 0L, interfaceC3901q, (C3402m6.f78675b << 12) | 6, 14);
            float fG = k00.a.g(72, interfaceC3901q, 6);
            j.f fVarE = j.f70622a.e();
            i iVarD = i.d(fG);
            boolean zX = interfaceC3901q.X(lVar) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new l() { // from class: qd0.k2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2890r3.w2(lVar, aVar, (da0.r) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            ed.q(null, arrayList, groupOption, true, true, c3387l6B, fVarE, iVarD, 0.0f, (l) objE2, interfaceC3901q, (z4.c.f91912g << 6) | 1600512, 257);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v1(int i11, z30.a aVar, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        r1(i11, aVar, interfaceC3901q, C3905q3.a(i12 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v2(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.r(semantics);
        return j0.f45804a;
    }

    public static final void w1(final List<Integer> values, final l<? super QuantityUpdate, j0> onUpdateQuantity, z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        final z30.a<j0> onDismiss = aVar;
        s.i(values, "values");
        s.i(onUpdateQuantity, "onUpdateQuantity");
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(823653395);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(values) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onUpdateQuantity) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(823653395, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.MultiBuyBottomSheet (ProductDetailScreenBottomSheets.kt:857)");
            }
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(null, null, null, null, ce0.a.c(), 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, aVar, null, null, null, null, h4.m.e(-1634080485, true, new r() { // from class: qd0.c1
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return C2890r3.x1(values, onUpdateQuantity, (o4.m) obj, (a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, 24576, (i12 << 9) & 458752, 6, 1015791);
            onDismiss = aVar;
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: qd0.d1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2890r3.z1(values, onUpdateQuantity, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w2(l lVar, z30.a aVar, da0.r it) {
        s.i(it, "it");
        lVar.invoke(it);
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x1(List list, final l lVar, o4.m modifier, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(modifier) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1634080485, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.MultiBuyBottomSheet.<anonymous> (ProductDetailScreenBottomSheets.kt:863)");
            }
            float f11 = 16;
            j.f fVarR = j.f70622a.r(i.j(f11));
            o4.m mVarP = e3.p(modifier, i.j(f11), 0.0f, 2, null);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901q, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarP);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            int i13 = i12;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.multibuy_header, interfaceC3901q, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(24), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(30), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            Integer num = (Integer) u.K0(list);
            C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.multibuy_text, new Object[]{Integer.valueOf(num != null ? num.intValue() : 1)}, interfaceC3901q, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            interfaceC3901q2.Y(-44731389);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final int iIntValue = ((Number) it.next()).intValue();
                String strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.multibuy_action, new Object[]{Integer.valueOf(iIntValue)}, interfaceC3901q2, 6);
                AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_plus, null, null, null, 14, null);
                o4.m mVarH = x3.h(o4.m.INSTANCE, 0.0f, 1, null);
                boolean zX = interfaceC3901q2.X(lVar) | interfaceC3901q2.d(iIntValue) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
                Object objE = interfaceC3901q2.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: qd0.i2
                        @Override // z30.a
                        public final Object invoke() {
                            return C2890r3.y1(lVar, iIntValue, aVar);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                C3027g2.b(strC, mVarH, null, false, accessibleIconParams, false, 0.0f, 0.0f, 0.0f, (z30.a) objE, interfaceC3901q2, 48, 492);
                interfaceC3901q2 = interfaceC3901q;
            }
            interfaceC3901q.R();
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x2(da0.r rVar, l lVar, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        s2(rVar, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y1(l lVar, int i11, z30.a aVar) {
        lVar.invoke(new QuantityUpdate(0, i11));
        if (aVar != null) {
        }
        return j0.f45804a;
    }

    public static final void y2(final Product currentVariant, final List<Product> variants, final EnumC1438s variantType, final l<? super Product, j0> onVariantSelected, final z30.a<j0> onDismiss, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        s.i(currentVariant, "currentVariant");
        s.i(variants, "variants");
        s.i(variantType, "variantType");
        s.i(onVariantSelected, "onVariantSelected");
        s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1670022594);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(currentVariant) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(variants) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.d(variantType.ordinal()) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(onVariantSelected) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i12 & 9363) != 9362, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1670022594, i12, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.bottomsheet.VariantSelectionBottomSheet (ProductDetailScreenBottomSheets.kt:539)");
            }
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: qd0.j1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C2890r3.z2((EnumC3523u7) obj));
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901q2 = interfaceC3901qJ;
            a9.p(x3.h(o4.m.INSTANCE, 0.0f, 1, null), C3430o4.T(true, (l) objE, interfaceC3901qJ, 54, 0), s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close_icon, interfaceC3901qJ, 6), null, ce0.a.c(), 0L, null, null, 0L, 0.0f, true, 0.0f, false, null, null, onDismiss, null, null, null, null, h4.m.e(-1707005898, true, new r() { // from class: qd0.k1
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return C2890r3.A2(variantType, variants, currentVariant, onVariantSelected, (o4.m) obj, (a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, (z4.c.f91912g << 6) | 24582, ((i12 << 3) & 458752) | 6, 6, 1014760);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: qd0.m1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2890r3.C2(currentVariant, variants, variantType, onVariantSelected, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z1(List list, l lVar, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        w1(list, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z2(EnumC3523u7 it) {
        s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }
}
