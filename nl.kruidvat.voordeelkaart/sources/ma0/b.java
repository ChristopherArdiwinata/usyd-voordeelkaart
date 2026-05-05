package ma0;

import com.adyen.threeds2.R;
import gk0.y;
import jk0.f;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.network.powerreviews.ReviewsResponse;

/* JADX INFO: compiled from: PowerReviewsDisplayService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u0000 \r2\u00020\u0001:\u0001\rJZ\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\t\u001a\u00020\b2\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\r\u0010\u000eJ\u0086\u0001\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000f\u001a\u00020\u00022\b\b\u0001\u0010\u0010\u001a\u00020\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lma0/b;", "", "", "merchantId", "", "locale", "products", "apiKey", "", "noConfig", "pageLocale", "Lgk0/y;", "Lnl/kruidvat/customer/app/network/powerreviews/ReviewsResponse;", "a", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "from", "pageSize", "searchTerm", "sort", "d", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f49684a;

    /* JADX INFO: renamed from: ma0.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PowerReviewsDisplayService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lma0/b$a;", "", "<init>", "()V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f49684a = new Companion();

        private Companion() {
        }
    }

    static /* synthetic */ Object b(b bVar, Integer num, String str, String str2, String str3, boolean z11, int i11, int i12, String str4, String str5, String str6, Continuation continuation, int i13, Object obj) {
        if (obj == null) {
            return bVar.d(num, str, str2, str3, (i13 & 16) != 0 ? true : z11, i11, i12, str4, str5, str6, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: geReviewsPageResponse");
    }

    static /* synthetic */ Object c(b bVar, Integer num, String str, String str2, String str3, boolean z11, String str4, Continuation continuation, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: geReviewsResponse");
        }
        if ((i11 & 16) != 0) {
            z11 = true;
        }
        return bVar.a(num, str, str2, str3, z11, str4, continuation);
    }

    @f("/m/{merchant}/l/{locale}/product/{pageIds}/reviews")
    Object a(@s("merchant") Integer num, @s("locale") String str, @s(encoded = true, value = "pageIds") String str2, @t("apikey") String str3, @t("_noconfig") boolean z11, @t("page_locale") String str4, Continuation<? super y<ReviewsResponse>> continuation);

    @f("/m/{merchant}/l/{locale}/product/{pageIds}/reviews")
    Object d(@s("merchant") Integer num, @s("locale") String str, @s(encoded = true, value = "pageIds") String str2, @t("apikey") String str3, @t("_noconfig") boolean z11, @t("paging.from") int i11, @t("paging.size") int i12, @t("page_locale") String str4, @t("search") String str5, @t("sort") String str6, Continuation<? super y<ReviewsResponse>> continuation);
}
