package ma0;

import com.adyen.threeds2.R;
import gk0.y;
import jk0.o;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.network.powerreviews.ReviewFlag;
import nl.kruidvat.customer.app.network.powerreviews.ReviewVote;

/* JADX INFO: compiled from: PowerReviewsWriteService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lma0/d;", "", "Lnl/kruidvat/customer/app/network/powerreviews/ReviewVote;", "reviewVote", "Lgk0/y;", "a", "(Lnl/kruidvat/customer/app/network/powerreviews/ReviewVote;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnl/kruidvat/customer/app/network/powerreviews/ReviewFlag;", "reviewFlag", "b", "(Lnl/kruidvat/customer/app/network/powerreviews/ReviewFlag;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface d {
    @o("/voteugc")
    Object a(@jk0.a ReviewVote reviewVote, Continuation<? super y<Object>> continuation);

    @o("/flagugc")
    Object b(@jk0.a ReviewFlag reviewFlag, Continuation<? super y<Object>> continuation);
}
