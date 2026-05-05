package ie0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.UserOffer;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent;
import java.util.List;
import kotlin.Metadata;
import uc0.MyKvUserPersonalOffer;

/* JADX INFO: compiled from: FetchOffersUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lie0/w;", "Lie0/c;", "Luc0/e;", "Luc0/k1;", "Lie0/w$a;", "<init>", "()V", "params", "a", "(Lie0/w$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w extends c<uc0.e<? extends MyKvUserPersonalOffer>, Params> {

    /* JADX INFO: renamed from: ie0.w$a, reason: from toString */
    /* JADX INFO: compiled from: FetchOffersUseCase.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012.\b\u0002\u0010\r\u001a(\u0012\u0006\b\u0001\u0012\u00020\n\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\u000b\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u001b\u0010 R=\u0010\r\u001a(\u0012\u0006\b\u0001\u0012\u00020\n\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\u000b\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\f8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#¨\u0006$"}, d2 = {"Lie0/w$a;", "", "", "activatedOfferNumber", "Lcom/ovolab/aswgandalf/model/GandalfAccountPersonalOffersComponent;", "personalOffersComponent", "", "Lcom/ovolab/asw/consumer2/network/model/user/UserOffer$Category;", "currentPersonalOffers", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lcom/ovolab/asw/consumer2/network/model/user/UserOffer;", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "userOffersResponse", "<init>", "(Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfAccountPersonalOffersComponent;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/network/ResponseApi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lcom/ovolab/aswgandalf/model/GandalfAccountPersonalOffersComponent;", "c", "()Lcom/ovolab/aswgandalf/model/GandalfAccountPersonalOffersComponent;", "Ljava/util/List;", "()Ljava/util/List;", "d", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "()Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class Params {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String activatedOfferNumber;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final GandalfAccountPersonalOffersComponent personalOffersComponent;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<UserOffer.Category> currentPersonalOffers;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final ResponseApi<? extends UserOffer, ? extends gk0.y<? extends UserOffer>> userOffersResponse;

        public Params(String str, GandalfAccountPersonalOffersComponent gandalfAccountPersonalOffersComponent, List<UserOffer.Category> list, ResponseApi<? extends UserOffer, ? extends gk0.y<? extends UserOffer>> responseApi) {
            this.activatedOfferNumber = str;
            this.personalOffersComponent = gandalfAccountPersonalOffersComponent;
            this.currentPersonalOffers = list;
            this.userOffersResponse = responseApi;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getActivatedOfferNumber() {
            return this.activatedOfferNumber;
        }

        public final List<UserOffer.Category> b() {
            return this.currentPersonalOffers;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final GandalfAccountPersonalOffersComponent getPersonalOffersComponent() {
            return this.personalOffersComponent;
        }

        public final ResponseApi<? extends UserOffer, ? extends gk0.y<? extends UserOffer>> d() {
            return this.userOffersResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Params)) {
                return false;
            }
            Params params = (Params) other;
            return kotlin.jvm.internal.s.e(this.activatedOfferNumber, params.activatedOfferNumber) && kotlin.jvm.internal.s.e(this.personalOffersComponent, params.personalOffersComponent) && kotlin.jvm.internal.s.e(this.currentPersonalOffers, params.currentPersonalOffers) && kotlin.jvm.internal.s.e(this.userOffersResponse, params.userOffersResponse);
        }

        public int hashCode() {
            String str = this.activatedOfferNumber;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            GandalfAccountPersonalOffersComponent gandalfAccountPersonalOffersComponent = this.personalOffersComponent;
            int iHashCode2 = (iHashCode + (gandalfAccountPersonalOffersComponent == null ? 0 : gandalfAccountPersonalOffersComponent.hashCode())) * 31;
            List<UserOffer.Category> list = this.currentPersonalOffers;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            ResponseApi<? extends UserOffer, ? extends gk0.y<? extends UserOffer>> responseApi = this.userOffersResponse;
            return iHashCode3 + (responseApi != null ? responseApi.hashCode() : 0);
        }

        public String toString() {
            return "Params(activatedOfferNumber=" + this.activatedOfferNumber + ", personalOffersComponent=" + this.personalOffersComponent + ", currentPersonalOffers=" + this.currentPersonalOffers + ", userOffersResponse=" + this.userOffersResponse + ")";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(ie0.w.Params r13, kotlin.coroutines.Continuation<? super uc0.e<uc0.MyKvUserPersonalOffer>> r14) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ie0.w.a(ie0.w$a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
