package td0;

import android.app.Application;
import androidx.view.e1;
import com.adyen.threeds2.R;
import da0.q;
import da0.r;
import f70.k;
import f70.o0;
import i70.b0;
import i70.p0;
import i70.r0;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import j$.time.ZonedDateTime;
import j$.time.temporal.ChronoUnit;
import java.util.List;
import kotlin.C3837g5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l30.m;
import l30.n;
import l30.s;
import l30.v;
import l9.l0;
import l9.m0;
import l9.n0;
import l9.x0;
import nl.kruidvat.customer.app.network.powerreviews.Paging;
import nl.kruidvat.customer.app.network.powerreviews.Review;
import nl.kruidvat.customer.app.network.powerreviews.ReviewVote;
import nl.kruidvat.customer.app.network.powerreviews.ReviewsResponse;
import nl.kruidvat.customer.app.network.powerreviews.b;
import pa0.c;
import z30.p;

/* JADX INFO: compiled from: ProductReviewsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 C2\u00020\u0001:\u0002DEB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\nJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\fJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\nR\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b-\u0010.R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u000201058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R#\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0<0;8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A¨\u0006F"}, d2 = {"Ltd0/i;", "Lpa0/c;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "productCode", "Ll30/j0;", "V", "(Ljava/lang/String;)V", "Q", "()V", "Lnl/kruidvat/customer/app/network/powerreviews/Review;", "review", "", "isPositive", "f0", "(Lnl/kruidvat/customer/app/network/powerreviews/Review;Z)V", "contactEmail", "Lda0/q;", "flagType", "flagComment", "e0", "(Lnl/kruidvat/customer/app/network/powerreviews/Review;Ljava/lang/String;Lda0/q;Ljava/lang/String;)V", "searchTerm", "O", "c0", "Lda0/r;", "sort", "X", "(Lda0/r;)V", "g", "Ljava/lang/String;", "getProductCode", "()Ljava/lang/String;", "setProductCode", "Lnl/kruidvat/customer/app/network/powerreviews/b;", "h", "Ll30/m;", m20.a.f49005b, "()Lnl/kruidvat/customer/app/network/powerreviews/b;", "powerReviewsDisplayController", "Lnl/kruidvat/customer/app/network/powerreviews/c;", "i", "T", "()Lnl/kruidvat/customer/app/network/powerreviews/c;", "powerReviewsWriteController", "Li70/b0;", "Ltd0/i$c;", "j", "Li70/b0;", "_uiState", "Li70/p0;", "k", "Li70/p0;", "U", "()Li70/p0;", "uiState", "Li70/g;", "Ll9/n0;", "Ltd0/a;", "l", "Li70/g;", "R", "()Li70/g;", "pagingData", "m", "b", "c", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i extends pa0.c {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f73535n = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String productCode;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final m powerReviewsDisplayController;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final m powerReviewsWriteController;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final b0<ReviewsDetailsUiState> _uiState;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final p0<ReviewsDetailsUiState> uiState;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final i70.g<n0<PdpReviewUiModel>> pagingData;

    /* JADX INFO: compiled from: ProductReviewsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.reviews.ProductReviewsViewModel$1", f = "ProductReviewsViewModel.kt", l = {46}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73542a;

        /* JADX INFO: renamed from: td0.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProductReviewsViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.reviews.ProductReviewsViewModel$1$1", f = "ProductReviewsViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lnl/kruidvat/customer/app/network/powerreviews/ReviewsResponse;", "searchResults", "Ll30/j0;", "<anonymous>", "(Lnl/kruidvat/customer/app/network/powerreviews/ReviewsResponse;)V"}, k = 3, mv = {2, 2, 0})
        static final class C1096a extends kotlin.coroutines.jvm.internal.m implements p<ReviewsResponse, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f73544a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f73545b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ i f73546c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1096a(i iVar, Continuation<? super C1096a> continuation) {
                super(2, continuation);
                this.f73546c = iVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ReviewsResponse reviewsResponse, Continuation<? super j0> continuation) {
                return ((C1096a) create(reviewsResponse, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                C1096a c1096a = new C1096a(this.f73546c, continuation);
                c1096a.f73545b = obj;
                return c1096a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object value;
                Paging paging;
                ReviewsResponse reviewsResponse = (ReviewsResponse) this.f73545b;
                q30.b.f();
                if (this.f73544a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                b0 b0Var = this.f73546c._uiState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, ReviewsDetailsUiState.b((ReviewsDetailsUiState) value, (reviewsResponse == null || (paging = reviewsResponse.getPaging()) == null) ? null : kotlin.coroutines.jvm.internal.b.d(paging.getTotalResults()), null, null, null, null, null, 62, null)));
                return j0.f45804a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return i.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f73542a;
            if (i11 == 0) {
                v.b(obj);
                b0<ReviewsResponse> b0VarJ = i.this.S().j();
                C1096a c1096a = new C1096a(i.this, null);
                this.f73542a = 1;
                if (i70.i.j(b0VarJ, c1096a, this) == objF) {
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

    /* JADX INFO: renamed from: td0.i$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ProductReviewsViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ltd0/i$b;", "", "<init>", "()V", "", "reviewDate", "Ll30/s;", "j$/time/temporal/ChronoUnit", "a", "(Ljava/lang/Long;)Ll30/s;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final s<Long, ChronoUnit> a(Long reviewDate) {
            if (reviewDate == null) {
                return null;
            }
            Instant instantOfEpochMilli = Instant.ofEpochMilli(reviewDate.longValue());
            ZoneOffset zoneOffset = ZoneOffset.UTC;
            ZonedDateTime zonedDateTimeAtZone = instantOfEpochMilli.atZone(zoneOffset);
            ChronoUnit chronoUnit = ChronoUnit.YEARS;
            long jBetween = chronoUnit.between(zonedDateTimeAtZone, LocalDateTime.now().H(zoneOffset));
            ChronoUnit chronoUnit2 = ChronoUnit.MONTHS;
            long jBetween2 = chronoUnit2.between(zonedDateTimeAtZone, LocalDateTime.now().H(zoneOffset));
            ChronoUnit chronoUnit3 = ChronoUnit.DAYS;
            long jBetween3 = chronoUnit3.between(zonedDateTimeAtZone, LocalDateTime.now().H(zoneOffset));
            return jBetween >= 1 ? new s<>(Long.valueOf(jBetween), chronoUnit) : jBetween2 >= 1 ? new s<>(Long.valueOf(jBetween2), chronoUnit2) : jBetween3 >= 1 ? new s<>(Long.valueOf(jBetween3), chronoUnit3) : new s<>(0L, ChronoUnit.HOURS);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: td0.i$c, reason: from toString */
    /* JADX INFO: compiled from: ProductReviewsViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJb\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010#\u001a\u0004\b!\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b\u001f\u0010%¨\u0006&"}, d2 = {"Ltd0/i$c;", "", "", "totalReviews", "", "upvotedReviews", "downvotedReviews", "reportedReviews", "", "currentSearchTerm", "Lda0/r;", "currentReviewSorting", "<init>", "(Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lda0/r;)V", "a", "(Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lda0/r;)Ltd0/i$c;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", "b", "Ljava/util/List;", "h", "()Ljava/util/List;", "c", "e", "d", "f", "Ljava/lang/String;", "Lda0/r;", "()Lda0/r;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class ReviewsDetailsUiState {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Integer totalReviews;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<Integer> upvotedReviews;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<Integer> downvotedReviews;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<Integer> reportedReviews;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final String currentSearchTerm;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final r currentReviewSorting;

        public ReviewsDetailsUiState() {
            this(null, null, null, null, null, null, 63, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ReviewsDetailsUiState b(ReviewsDetailsUiState reviewsDetailsUiState, Integer num, List list, List list2, List list3, String str, r rVar, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                num = reviewsDetailsUiState.totalReviews;
            }
            if ((i11 & 2) != 0) {
                list = reviewsDetailsUiState.upvotedReviews;
            }
            if ((i11 & 4) != 0) {
                list2 = reviewsDetailsUiState.downvotedReviews;
            }
            if ((i11 & 8) != 0) {
                list3 = reviewsDetailsUiState.reportedReviews;
            }
            if ((i11 & 16) != 0) {
                str = reviewsDetailsUiState.currentSearchTerm;
            }
            if ((i11 & 32) != 0) {
                rVar = reviewsDetailsUiState.currentReviewSorting;
            }
            String str2 = str;
            r rVar2 = rVar;
            return reviewsDetailsUiState.a(num, list, list2, list3, str2, rVar2);
        }

        public final ReviewsDetailsUiState a(Integer totalReviews, List<Integer> upvotedReviews, List<Integer> downvotedReviews, List<Integer> reportedReviews, String currentSearchTerm, r currentReviewSorting) {
            kotlin.jvm.internal.s.i(upvotedReviews, "upvotedReviews");
            kotlin.jvm.internal.s.i(downvotedReviews, "downvotedReviews");
            kotlin.jvm.internal.s.i(reportedReviews, "reportedReviews");
            kotlin.jvm.internal.s.i(currentReviewSorting, "currentReviewSorting");
            return new ReviewsDetailsUiState(totalReviews, upvotedReviews, downvotedReviews, reportedReviews, currentSearchTerm, currentReviewSorting);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final r getCurrentReviewSorting() {
            return this.currentReviewSorting;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getCurrentSearchTerm() {
            return this.currentSearchTerm;
        }

        public final List<Integer> e() {
            return this.downvotedReviews;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewsDetailsUiState)) {
                return false;
            }
            ReviewsDetailsUiState reviewsDetailsUiState = (ReviewsDetailsUiState) other;
            return kotlin.jvm.internal.s.e(this.totalReviews, reviewsDetailsUiState.totalReviews) && kotlin.jvm.internal.s.e(this.upvotedReviews, reviewsDetailsUiState.upvotedReviews) && kotlin.jvm.internal.s.e(this.downvotedReviews, reviewsDetailsUiState.downvotedReviews) && kotlin.jvm.internal.s.e(this.reportedReviews, reviewsDetailsUiState.reportedReviews) && kotlin.jvm.internal.s.e(this.currentSearchTerm, reviewsDetailsUiState.currentSearchTerm) && this.currentReviewSorting == reviewsDetailsUiState.currentReviewSorting;
        }

        public final List<Integer> f() {
            return this.reportedReviews;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final Integer getTotalReviews() {
            return this.totalReviews;
        }

        public final List<Integer> h() {
            return this.upvotedReviews;
        }

        public int hashCode() {
            Integer num = this.totalReviews;
            int iHashCode = (((((((num == null ? 0 : num.hashCode()) * 31) + this.upvotedReviews.hashCode()) * 31) + this.downvotedReviews.hashCode()) * 31) + this.reportedReviews.hashCode()) * 31;
            String str = this.currentSearchTerm;
            return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.currentReviewSorting.hashCode();
        }

        public String toString() {
            return "ReviewsDetailsUiState(totalReviews=" + this.totalReviews + ", upvotedReviews=" + this.upvotedReviews + ", downvotedReviews=" + this.downvotedReviews + ", reportedReviews=" + this.reportedReviews + ", currentSearchTerm=" + this.currentSearchTerm + ", currentReviewSorting=" + this.currentReviewSorting + ")";
        }

        public ReviewsDetailsUiState(Integer num, List<Integer> upvotedReviews, List<Integer> downvotedReviews, List<Integer> reportedReviews, String str, r currentReviewSorting) {
            kotlin.jvm.internal.s.i(upvotedReviews, "upvotedReviews");
            kotlin.jvm.internal.s.i(downvotedReviews, "downvotedReviews");
            kotlin.jvm.internal.s.i(reportedReviews, "reportedReviews");
            kotlin.jvm.internal.s.i(currentReviewSorting, "currentReviewSorting");
            this.totalReviews = num;
            this.upvotedReviews = upvotedReviews;
            this.downvotedReviews = downvotedReviews;
            this.reportedReviews = reportedReviews;
            this.currentSearchTerm = str;
            this.currentReviewSorting = currentReviewSorting;
        }

        public /* synthetic */ ReviewsDetailsUiState(Integer num, List list, List list2, List list3, String str, r rVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? u.n() : list, (i11 & 4) != 0 ? u.n() : list2, (i11 & 8) != 0 ? u.n() : list3, (i11 & 16) != 0 ? null : str, (i11 & 32) != 0 ? r.NEWEST : rVar);
        }
    }

    /* JADX INFO: compiled from: ProductReviewsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.reviews.ProductReviewsViewModel$reportReview$1", f = "ProductReviewsViewModel.kt", l = {R.styleable.AppCompatTheme_windowActionBar}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73553a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Review f73555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f73556d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ q f73557e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f73558f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Review review, String str, q qVar, String str2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f73555c = review;
            this.f73556d = str;
            this.f73557e = qVar;
            this.f73558f = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return i.this.new d(this.f73555c, this.f73556d, this.f73557e, this.f73558f, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE;
            Object value;
            ReviewsDetailsUiState reviewsDetailsUiState;
            List<Integer> listF;
            Integer ugcId;
            Object value2;
            c.EventUiState eventUiState;
            Object objF = q30.b.f();
            int i11 = this.f73553a;
            if (i11 == 0) {
                v.b(obj);
                nl.kruidvat.customer.app.network.powerreviews.c cVarT = i.this.T();
                Review review = this.f73555c;
                String str = this.f73556d;
                q qVar = this.f73557e;
                String str2 = this.f73558f;
                this.f73553a = 1;
                objE = cVarT.e(review, str, qVar, str2, this);
                if (objE == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                objE = obj;
            }
            boolean zBooleanValue = ((Boolean) objE).booleanValue();
            i.this.y().l(kotlin.coroutines.jvm.internal.b.a(false));
            if (zBooleanValue) {
                b0 b0Var = i.this._uiState;
                Review review2 = this.f73555c;
                do {
                    value = b0Var.getValue();
                    reviewsDetailsUiState = (ReviewsDetailsUiState) value;
                    listF = reviewsDetailsUiState.f();
                    ugcId = review2.getUgcId();
                    kotlin.jvm.internal.s.f(ugcId);
                } while (!b0Var.d(value, ReviewsDetailsUiState.b(reviewsDetailsUiState, null, null, null, u.Q0(listF, ugcId), null, null, 55, null)));
                b0 b0VarZ = i.this.z();
                do {
                    value2 = b0VarZ.getValue();
                    eventUiState = (c.EventUiState) value2;
                } while (!b0VarZ.d(value2, eventUiState.a(C3837g5.s(u.Q0(eventUiState.b(), c.a.C0942c.f61161b)))));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductReviewsViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.reviews.ProductReviewsViewModel$voteReview$1", f = "ProductReviewsViewModel.kt", l = {R.styleable.AppCompatTheme_panelMenuListTheme}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f73559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f73560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f73561c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i f73562d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Review f73563e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(boolean z11, i iVar, Review review, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f73561c = z11;
            this.f73562d = iVar;
            this.f73563e = review;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new e(this.f73561c, this.f73562d, this.f73563e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            ReviewVote.VoteType voteType;
            Object value;
            ReviewsDetailsUiState reviewsDetailsUiStateB;
            Object objF = q30.b.f();
            int i11 = this.f73560b;
            if (i11 == 0) {
                v.b(obj);
                boolean z11 = this.f73561c;
                if (z11) {
                    voteType = ReviewVote.VoteType.helpful;
                } else {
                    if (z11) {
                        throw new NoWhenBranchMatchedException();
                    }
                    voteType = ReviewVote.VoteType.unhelpful;
                }
                nl.kruidvat.customer.app.network.powerreviews.c cVarT = this.f73562d.T();
                Review review = this.f73563e;
                this.f73559a = l.a(voteType);
                this.f73560b = 1;
                obj = cVarT.f(review, voteType, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            this.f73562d.y().l(kotlin.coroutines.jvm.internal.b.a(false));
            if (zBooleanValue) {
                b0 b0Var = this.f73562d._uiState;
                boolean z12 = this.f73561c;
                Review review2 = this.f73563e;
                do {
                    value = b0Var.getValue();
                    ReviewsDetailsUiState reviewsDetailsUiState = (ReviewsDetailsUiState) value;
                    if (z12) {
                        List<Integer> listH = reviewsDetailsUiState.h();
                        Integer ugcId = review2.getUgcId();
                        kotlin.jvm.internal.s.f(ugcId);
                        reviewsDetailsUiStateB = ReviewsDetailsUiState.b(reviewsDetailsUiState, null, u.Q0(listH, ugcId), u.M0(reviewsDetailsUiState.e(), review2.getUgcId()), null, null, null, 57, null);
                    } else {
                        List<Integer> listH2 = reviewsDetailsUiState.h();
                        Integer ugcId2 = review2.getUgcId();
                        kotlin.jvm.internal.s.f(ugcId2);
                        reviewsDetailsUiStateB = ReviewsDetailsUiState.b(reviewsDetailsUiState, null, u.M0(listH2, ugcId2), u.Q0(reviewsDetailsUiState.e(), review2.getUgcId()), null, null, null, 57, null);
                    }
                } while (!b0Var.d(value, reviewsDetailsUiStateB));
            }
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Application application) {
        super(application);
        kotlin.jvm.internal.s.i(application, "application");
        this.powerReviewsDisplayController = n.b(new z30.a() { // from class: td0.b
            @Override // z30.a
            public final Object invoke() {
                return i.a0();
            }
        });
        this.powerReviewsWriteController = n.b(new z30.a() { // from class: td0.c
            @Override // z30.a
            public final Object invoke() {
                return i.b0();
            }
        });
        b0<ReviewsDetailsUiState> b0VarA = r0.a(new ReviewsDetailsUiState(null, null, null, null, null, null, 63, null));
        this._uiState = b0VarA;
        this.uiState = b0VarA;
        k.d(e1.a(this), f70.e1.a(), null, new a(null), 2, null);
        this.pagingData = l9.d.a(new l0(new m0(20, 0, false, 20, 0, 0, 50, null), 0, new z30.a() { // from class: td0.d
            @Override // z30.a
            public final Object invoke() {
                return i.Z(this.f73531a);
            }
        }).a(), e1.a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b.SearchParams P(String str, b.SearchParams it) {
        kotlin.jvm.internal.s.i(it, "it");
        return b.SearchParams.e(it, str, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final nl.kruidvat.customer.app.network.powerreviews.b S() {
        return (nl.kruidvat.customer.app.network.powerreviews.b) this.powerReviewsDisplayController.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final nl.kruidvat.customer.app.network.powerreviews.c T() {
        return (nl.kruidvat.customer.app.network.powerreviews.c) this.powerReviewsWriteController.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b.SearchParams W(b.SearchParams it) {
        kotlin.jvm.internal.s.i(it, "it");
        return b.SearchParams.e(it, null, r.NEWEST, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b.SearchParams Y(r rVar, b.SearchParams it) {
        kotlin.jvm.internal.s.i(it, "it");
        return b.SearchParams.e(it, null, rVar, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x0 Z(i iVar) {
        return iVar.S().h(iVar.productCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nl.kruidvat.customer.app.network.powerreviews.b a0() {
        return nl.kruidvat.customer.app.network.powerreviews.b.INSTANCE.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nl.kruidvat.customer.app.network.powerreviews.c b0() {
        return nl.kruidvat.customer.app.network.powerreviews.c.INSTANCE.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b.SearchParams d0(b.SearchParams it) {
        kotlin.jvm.internal.s.i(it, "it");
        return b.SearchParams.e(it, null, null, 2, null);
    }

    public final void O(String searchTerm) {
        kotlin.jvm.internal.s.i(searchTerm, "searchTerm");
        b0<ReviewsDetailsUiState> b0Var = this._uiState;
        while (true) {
            ReviewsDetailsUiState value = b0Var.getValue();
            final String str = searchTerm;
            if (b0Var.d(value, ReviewsDetailsUiState.b(value, null, null, null, null, str, null, 47, null))) {
                S().o(new z30.l() { // from class: td0.h
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return i.P(str, (b.SearchParams) obj);
                    }
                });
                return;
            }
            searchTerm = str;
        }
    }

    public final void Q() {
        b0<ReviewsDetailsUiState> b0Var = this._uiState;
        do {
        } while (!b0Var.d(b0Var.getValue(), new ReviewsDetailsUiState(null, null, null, null, null, null, 63, null)));
        this.productCode = null;
        S().n();
    }

    public final i70.g<n0<PdpReviewUiModel>> R() {
        return this.pagingData;
    }

    public final p0<ReviewsDetailsUiState> U() {
        return this.uiState;
    }

    public final void V(String productCode) {
        kotlin.jvm.internal.s.i(productCode, "productCode");
        this.productCode = productCode;
        S().o(new z30.l() { // from class: td0.g
            @Override // z30.l
            public final Object invoke(Object obj) {
                return i.W((b.SearchParams) obj);
            }
        });
    }

    public final void X(r sort) {
        kotlin.jvm.internal.s.i(sort, "sort");
        b0<ReviewsDetailsUiState> b0Var = this._uiState;
        while (true) {
            ReviewsDetailsUiState value = b0Var.getValue();
            final r rVar = sort;
            if (b0Var.d(value, ReviewsDetailsUiState.b(value, null, null, null, null, null, rVar, 31, null))) {
                S().o(new z30.l() { // from class: td0.e
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return i.Y(rVar, (b.SearchParams) obj);
                    }
                });
                return;
            }
            sort = rVar;
        }
    }

    public final void c0() {
        ReviewsDetailsUiState value;
        b0<ReviewsDetailsUiState> b0Var = this._uiState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, ReviewsDetailsUiState.b(value, null, null, null, null, null, null, 47, null)));
        S().o(new z30.l() { // from class: td0.f
            @Override // z30.l
            public final Object invoke(Object obj) {
                return i.d0((b.SearchParams) obj);
            }
        });
    }

    public final void e0(Review review, String contactEmail, q flagType, String flagComment) {
        kotlin.jvm.internal.s.i(review, "review");
        kotlin.jvm.internal.s.i(contactEmail, "contactEmail");
        kotlin.jvm.internal.s.i(flagType, "flagType");
        y().l(Boolean.TRUE);
        k.d(e1.a(this), f70.e1.a(), null, new d(review, contactEmail, flagType, flagComment, null), 2, null);
    }

    public final void f0(Review review, boolean isPositive) {
        kotlin.jvm.internal.s.i(review, "review");
        k.d(e1.a(this), f70.e1.b(), null, new e(isPositive, this, review, null), 2, null);
    }
}
