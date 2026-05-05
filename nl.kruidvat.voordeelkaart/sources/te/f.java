package te;

import ag.EncryptedCard;
import ag.b;
import androidx.view.LifecycleOwner;
import com.adyen.checkout.card.internal.data.model.Brand;
import com.adyen.checkout.card.internal.data.model.DetectedCardType;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.internal.data.model.StatusResponse;
import com.adyen.checkout.components.core.paymentmethod.CardPaymentMethod;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.checkout.cse.EncryptionException;
import com.adyen.checkout.ui.core.internal.data.model.AddressItem;
import com.adyen.threeds2.R;
import com.adyen.threeds2.ThreeDS2Service;
import df.LookupAddress;
import f70.o0;
import ff.a;
import i70.b0;
import i70.l0;
import i70.p0;
import i70.r0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import ne.BinLookupData;
import ne.CardComponentState;
import of.AddressInputModel;
import of.FieldState;
import of.t;
import ol.u;
import ol.v;
import ol.w;
import pl.AddressListItem;
import pl.AddressOutputData;
import pl.g;
import sf.CardBrand;
import sf.b;
import te.a;
import ue.CardComponentParams;
import ue.CardInputData;
import ue.CardListItem;
import ue.CardOutputData;
import ue.DualBrandData;
import ue.InstallmentParams;
import ve.InstallmentModel;
import yf.ExpiryDate;

/* JADX INFO: compiled from: DefaultCardDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0092\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 µ\u00022\u00020\u00012\u00020\u0002:\u0002¹\u0001B\u008f\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020'H\u0002¢\u0006\u0004\b,\u0010+J\u000f\u0010-\u001a\u00020'H\u0002¢\u0006\u0004\b-\u0010+J\u000f\u0010.\u001a\u00020'H\u0002¢\u0006\u0004\b.\u0010+J\u000f\u0010/\u001a\u00020'H\u0002¢\u0006\u0004\b/\u0010+J\u000f\u00100\u001a\u00020'H\u0002¢\u0006\u0004\b0\u0010+J?\u00107\u001a\u00020'2\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u000202012\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u000204012\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020401H\u0002¢\u0006\u0004\b7\u00108J?\u0010:\u001a\u0002092\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u000202012\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u000204012\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020401H\u0002¢\u0006\u0004\b:\u0010;J+\u0010?\u001a\u00020>2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<012\f\u00103\u001a\b\u0012\u0004\u0012\u00020201H\u0002¢\u0006\u0004\b?\u0010@J\u0019\u0010B\u001a\u00020\u001a2\b\b\u0002\u0010A\u001a\u000209H\u0002¢\u0006\u0004\bB\u0010CJ\u0015\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001a0DH\u0002¢\u0006\u0004\bE\u0010FJ-\u0010L\u001a\b\u0012\u0004\u0012\u00020G0K2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020>2\u0006\u0010J\u001a\u00020>H\u0002¢\u0006\u0004\bL\u0010MJ'\u0010Q\u001a\b\u0012\u0004\u0012\u00020G0K2\u0006\u0010N\u001a\u00020G2\b\u0010P\u001a\u0004\u0018\u00010OH\u0002¢\u0006\u0004\bQ\u0010RJ'\u0010U\u001a\b\u0012\u0004\u0012\u00020G0K2\u0006\u0010S\u001a\u00020G2\b\u0010T\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\bU\u0010VJ\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020G0K2\u0006\u0010W\u001a\u00020GH\u0002¢\u0006\u0004\bX\u0010YJ\u001d\u0010[\u001a\b\u0012\u0004\u0012\u00020G0K2\u0006\u0010Z\u001a\u00020GH\u0002¢\u0006\u0004\b[\u0010YJ\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020G0K2\u0006\u0010\\\u001a\u00020GH\u0002¢\u0006\u0004\b]\u0010YJ\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020G0K2\u0006\u0010^\u001a\u00020GH\u0002¢\u0006\u0004\b_\u0010YJE\u0010f\u001a\u00020e2\u0006\u0010a\u001a\u00020`2\u0006\u0010c\u001a\u00020b2\b\u0010d\u001a\u0004\u0018\u0001022\f\u00105\u001a\b\u0012\u0004\u0012\u000204012\f\u00106\u001a\b\u0012\u0004\u0012\u00020401H\u0002¢\u0006\u0004\bf\u0010gJ\u0019\u0010j\u001a\u00020>2\b\b\u0002\u0010i\u001a\u00020hH\u0002¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00020>H\u0002¢\u0006\u0004\bl\u0010mJ\u000f\u0010n\u001a\u00020>H\u0002¢\u0006\u0004\bn\u0010mJ\u000f\u0010o\u001a\u00020hH\u0002¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020>H\u0002¢\u0006\u0004\bq\u0010mJ\u0017\u0010r\u001a\u00020>2\u0006\u0010c\u001a\u00020bH\u0002¢\u0006\u0004\br\u0010sJ\u0011\u0010t\u001a\u0004\u0018\u00010GH\u0002¢\u0006\u0004\bt\u0010uJ1\u0010|\u001a\b\u0012\u0004\u0012\u00020{012\b\u0010w\u001a\u0004\u0018\u00010v2\b\u0010y\u001a\u0004\u0018\u00010x2\u0006\u0010z\u001a\u00020>H\u0002¢\u0006\u0004\b|\u0010}J\u000f\u0010~\u001a\u00020'H\u0002¢\u0006\u0004\b~\u0010+J\u001c\u0010\u0080\u0001\u001a\u00020'2\b\u0010\u007f\u001a\u0004\u0018\u00010GH\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001c\u0010\u0082\u0001\u001a\u00020h2\b\u0010d\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001c\u0010\u0084\u0001\u001a\u00020h2\b\u0010P\u001a\u0004\u0018\u00010OH\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J%\u0010\u0087\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010{0K2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010{H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001JA\u0010\u008e\u0001\u001a\u00020\u001a2\b\u0010\u008a\u0001\u001a\u00030\u0089\u00012\u0007\u0010\u008b\u0001\u001a\u0002092\u0006\u0010H\u001a\u00020G2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010x2\u0007\u0010\u008d\u0001\u001a\u00020GH\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0011\u0010\u0090\u0001\u001a\u00020>H\u0002¢\u0006\u0005\b\u0090\u0001\u0010mJ\u001c\u0010\u0093\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u0091\u0001\u001a\u00020GH\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J-\u0010\u0098\u0001\u001a\n\u0012\u0005\u0012\u00030\u0095\u00010\u0097\u00012\b\u0010\u0096\u0001\u001a\u00030\u0095\u00012\u0007\u0010\u008b\u0001\u001a\u000209H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001b\u0010\u009b\u0001\u001a\u00020>2\u0007\u0010\u009a\u0001\u001a\u000209H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J&\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020<012\f\u00103\u001a\b\u0012\u0004\u0012\u00020201H\u0002¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J.\u0010¡\u0001\u001a\u0004\u0018\u00010G2\f\u00103\u001a\b\u0012\u0004\u0012\u000202012\n\u0010 \u0001\u001a\u0005\u0018\u00010\u009f\u0001H\u0002¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0012\u0010£\u0001\u001a\u00020'H\u0096\u0001¢\u0006\u0005\b£\u0001\u0010+J#\u0010¤\u0001\u001a\u00020'2\u0006\u0010&\u001a\u00020%2\u0006\u0010a\u001a\u00020`H\u0096\u0001¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u001d\u0010¨\u0001\u001a\u00020>2\b\u0010§\u0001\u001a\u00030¦\u0001H\u0096\u0001¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u001c\u0010«\u0001\u001a\u00020'2\u0007\u0010ª\u0001\u001a\u00020GH\u0096\u0001¢\u0006\u0006\b«\u0001\u0010\u0081\u0001J\u0012\u0010¬\u0001\u001a\u00020'H\u0096\u0001¢\u0006\u0005\b¬\u0001\u0010+J\u0012\u0010\u00ad\u0001\u001a\u00020'H\u0096\u0001¢\u0006\u0005\b\u00ad\u0001\u0010+J\u0019\u0010®\u0001\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0005\b®\u0001\u0010)JA\u0010´\u0001\u001a\u00020'2\b\u0010°\u0001\u001a\u00030¯\u00012\u0006\u0010&\u001a\u00020%2\u001b\u0010³\u0001\u001a\u0016\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u001a0²\u0001\u0012\u0004\u0012\u00020'0±\u0001H\u0016¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u0011\u0010¶\u0001\u001a\u00020'H\u0016¢\u0006\u0005\b¶\u0001\u0010+J)\u0010¹\u0001\u001a\u00020'2\u0015\u0010¸\u0001\u001a\u0010\u0012\u0005\u0012\u00030·\u0001\u0012\u0004\u0012\u00020'0±\u0001H\u0016¢\u0006\u0006\b¹\u0001\u0010º\u0001J(\u0010»\u0001\u001a\u00020'2\u0014\u0010¸\u0001\u001a\u000f\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020'0±\u0001H\u0016¢\u0006\u0006\b»\u0001\u0010º\u0001J\u0011\u0010¼\u0001\u001a\u00020GH\u0016¢\u0006\u0005\b¼\u0001\u0010uJ\u001a\u0010½\u0001\u001a\u00020'2\u0006\u0010A\u001a\u000209H\u0001¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u0011\u0010¿\u0001\u001a\u00020'H\u0016¢\u0006\u0005\b¿\u0001\u0010+J\u0011\u0010À\u0001\u001a\u00020'H\u0016¢\u0006\u0005\bÀ\u0001\u0010+J\u0011\u0010Á\u0001\u001a\u00020>H\u0016¢\u0006\u0005\bÁ\u0001\u0010mJ\u0011\u0010Â\u0001\u001a\u00020>H\u0016¢\u0006\u0005\bÂ\u0001\u0010mJ\u0011\u0010Ã\u0001\u001a\u00020>H\u0016¢\u0006\u0005\bÃ\u0001\u0010mJ*\u0010Å\u0001\u001a\u00020'2\u0016\u0010Ä\u0001\u001a\u0011\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020'\u0018\u00010±\u0001H\u0016¢\u0006\u0006\bÅ\u0001\u0010º\u0001J1\u0010Ç\u0001\u001a\u00020'2\u001d\u0010Ä\u0001\u001a\u0018\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Æ\u000101\u0012\u0004\u0012\u00020'\u0018\u00010±\u0001H\u0016¢\u0006\u0006\bÇ\u0001\u0010º\u0001J\u001c\u0010Ê\u0001\u001a\u00020'2\b\u0010É\u0001\u001a\u00030È\u0001H\u0016¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\"\u0010Í\u0001\u001a\u00020'2\u000e\u0010Ì\u0001\u001a\t\u0012\u0005\u0012\u00030¦\u000101H\u0016¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J\u001c\u0010Ñ\u0001\u001a\u00020'2\b\u0010Ð\u0001\u001a\u00030Ï\u0001H\u0016¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J\u001b\u0010Ô\u0001\u001a\u00020'2\u0007\u0010Ó\u0001\u001a\u00020>H\u0016¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J\u001b\u0010×\u0001\u001a\u00020'2\u0007\u0010Ö\u0001\u001a\u00020>H\u0016¢\u0006\u0006\b×\u0001\u0010Õ\u0001J?\u0010Ü\u0001\u001a\u00020'2\b\u0010Ø\u0001\u001a\u00030\u0092\u00012\t\u0010Ù\u0001\u001a\u0004\u0018\u00010G2\n\u0010Ú\u0001\u001a\u0005\u0018\u00010\u0092\u00012\n\u0010Û\u0001\u001a\u0005\u0018\u00010\u0092\u0001H\u0016¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001J\u0011\u0010Þ\u0001\u001a\u00020'H\u0016¢\u0006\u0005\bÞ\u0001\u0010+R\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010ß\u0001R\u0016\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u001e\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bâ\u0001\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001R\u0016\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010ê\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0001\u0010ì\u0001R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010í\u0001R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010ô\u0001R\u0016\u0010\u001c\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010÷\u0001R\u0016\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010ø\u0001R\u0016\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R\u0018\u0010ü\u0001\u001a\u00030·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010û\u0001R\u001b\u0010þ\u0001\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010ý\u0001R\u001e\u0010\u0082\u0002\u001a\t\u0012\u0004\u0012\u0002090ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R$\u0010\u0084\u0002\u001a\b\u0012\u0004\u0012\u0002090D8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b»\u0001\u0010\u0083\u0002\u001a\u0005\bâ\u0001\u0010FR%\u0010\u0087\u0002\u001a\b\u0012\u0004\u0012\u00020e0D8VX\u0096\u0084\u0002¢\u0006\u000f\n\u0006\b«\u0001\u0010\u0085\u0002\u001a\u0005\b\u0086\u0002\u0010FR\u001e\u0010\u0089\u0002\u001a\t\u0012\u0004\u0012\u00020\u001a0ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0002\u0010\u0081\u0002R$\u0010\u008c\u0002\u001a\b\u0012\u0004\u0012\u00020\u001a0D8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u008a\u0002\u0010\u0083\u0002\u001a\u0005\b\u008b\u0002\u0010FR\u001f\u0010\u0091\u0002\u001a\n\u0012\u0005\u0012\u00030\u008e\u00020\u008d\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0002\u0010\u0090\u0002R%\u0010\u0094\u0002\u001a\t\u0012\u0005\u0012\u00030\u008e\u00020D8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0092\u0002\u0010\u0083\u0002\u001a\u0005\b\u0093\u0002\u0010FR\u001b\u0010\u0096\u0002\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010\u0095\u0002R!\u0010\u0099\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0097\u00020ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0081\u0002R'\u0010\u009a\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0097\u00020D8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b¤\u0001\u0010\u0083\u0002\u001a\u0005\bò\u0001\u0010FR$\u0010\u009c\u0002\u001a\b\u0012\u0004\u0012\u00020\u001a0D8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\bÅ\u0001\u0010\u0083\u0002\u001a\u0005\b\u009b\u0002\u0010FR%\u0010 \u0002\u001a\t\u0012\u0005\u0012\u00030\u009d\u00020D8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u009e\u0002\u0010\u0083\u0002\u001a\u0005\b\u009f\u0002\u0010FR%\u0010£\u0002\u001a\t\u0012\u0005\u0012\u00030¡\u00020D8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b¢\u0002\u0010\u0083\u0002\u001a\u0005\b\u0080\u0002\u0010FR(\u0010¥\u0002\u001a\u0011\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020'\u0018\u00010±\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010¤\u0002R/\u0010¦\u0002\u001a\u0018\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Æ\u000101\u0012\u0004\u0012\u00020'\u0018\u00010±\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010¤\u0002R\u0016\u0010&\u001a\u00020%8BX\u0082\u0004¢\u0006\b\u001a\u0006\b§\u0002\u0010¨\u0002R\u0018\u0010«\u0002\u001a\u00030©\u00028\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0088\u0002\u0010ª\u0002R\u001e\u0010¬\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010G0D8\u0016X\u0096\u0005¢\u0006\u0007\u001a\u0005\b\u0092\u0002\u0010FR\u001d\u0010¯\u0002\u001a\t\u0012\u0005\u0012\u00030\u00ad\u00020D8\u0016X\u0096\u0005¢\u0006\u0007\u001a\u0005\b®\u0002\u0010FR\u001c\u0010°\u0002\u001a\b\u0012\u0004\u0012\u00020`0D8\u0016X\u0096\u0005¢\u0006\u0007\u001a\u0005\b\u0098\u0002\u0010FR\u0017\u0010³\u0002\u001a\u00020e8VX\u0096\u0004¢\u0006\b\u001a\u0006\b±\u0002\u0010²\u0002R\u0016\u0010A\u001a\u0002098VX\u0096\u0004¢\u0006\b\u001a\u0006\bà\u0001\u0010´\u0002¨\u0006¶\u0002"}, d2 = {"Lte/f;", "Lte/c;", "Lol/c;", "Lef/v;", "observerRepository", "Lkf/f;", "publicKeyRepository", "Lue/d;", "componentParams", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "Lff/b;", "analyticsManager", "Lnl/a;", "addressRepository", "Lqe/c;", "detectCardTypeRepository", "Lte/d;", "cardValidationMapper", "Lbg/b;", "cardEncryptor", "Lbg/c;", "genericEncryptor", "Lol/w;", "Lne/d;", "submitHandler", "addressLookupDelegate", "Lte/b;", "cardConfigDataGenerator", "Lwe/i;", "dualBrandedCardHandler", "Lmf/d;", "sdkDataProvider", "<init>", "(Lef/v;Lkf/f;Lue/d;Lcom/adyen/checkout/components/core/PaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lff/b;Lnl/a;Lqe/c;Lte/d;Lbg/b;Lbg/c;Lol/w;Lol/c;Lte/b;Lwe/i;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "E0", "(Lf70/o0;)V", "s0", "()V", "S0", "Y0", "Z0", "X0", "a1", "", "Lcom/adyen/checkout/card/internal/data/model/a;", "detectedCardTypes", "Lpl/b;", "countryOptions", "stateOptions", "c1", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Lue/h;", "q0", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lue/h;", "Lue/g;", "cardBrands", "", "G0", "(Ljava/util/List;Ljava/util/List;)Z", "outputData", "o0", "(Lue/h;)Lne/d;", "Li70/g;", "D0", "()Li70/g;", "", "cardNumber", "enableLuhnCheck", "isBrandSupported", "Lof/l;", "f1", "(Ljava/lang/String;ZZ)Lof/l;", "expiryDate", "Lcom/adyen/checkout/card/internal/data/model/Brand$d;", "expiryDatePolicy", "g1", "(Ljava/lang/String;Lcom/adyen/checkout/card/internal/data/model/Brand$d;)Lof/l;", "securityCode", "cardType", "k1", "(Ljava/lang/String;Lcom/adyen/checkout/card/internal/data/model/a;)Lof/l;", "holderName", "h1", "(Ljava/lang/String;)Lof/l;", "socialSecurityNumber", "l1", "kcpBirthDateOrTaxNumber", "i1", "kcpCardPassword", "j1", "Lof/a;", "addressInputModel", "Lol/b;", "addressFormUIState", "detectedCardType", "Lpl/f;", "e1", "(Lof/a;Lol/b;Lcom/adyen/checkout/card/internal/data/model/a;Ljava/util/List;Ljava/util/List;)Lpl/f;", "Lue/j;", "cvcUIState", "H0", "(Lue/j;)Z", "M0", "()Z", "L0", "z0", "()Lue/j;", "J0", "F0", "(Lol/b;)Z", "y0", "()Ljava/lang/String;", "Lue/m;", "installmentParams", "Lsf/c;", "cardBrand", "isCardTypeReliable", "Lve/d0;", "A0", "(Lue/m;Lsf/c;Z)Ljava/util/List;", "U0", "countryCode", "V0", "(Ljava/lang/String;)V", "N0", "(Lcom/adyen/checkout/card/internal/data/model/a;)Lue/j;", "O0", "(Lcom/adyen/checkout/card/internal/data/model/Brand$d;)Lue/j;", "installmentModel", "P0", "(Lve/d0;)Lof/l;", "Lag/a;", "encryptedCard", "stateOutputData", "firstCardBrand", "binValue", "R0", "(Lag/a;Lue/h;Ljava/lang/String;Lsf/c;Ljava/lang/String;)Lne/d;", "W0", "input", "", "B0", "(Ljava/lang/String;)I", "Lcom/adyen/checkout/components/core/paymentmethod/CardPaymentMethod;", "cardPaymentMethod", "Lcom/adyen/checkout/components/core/PaymentComponentData;", "Q0", "(Lcom/adyen/checkout/components/core/paymentmethod/CardPaymentMethod;Lue/h;)Lcom/adyen/checkout/components/core/PaymentComponentData;", "cardOutputData", "K0", "(Lue/h;)Z", "u0", "(Ljava/util/List;)Ljava/util/List;", "Lue/i;", "dualBrandData", "t0", "(Ljava/util/List;Lue/i;)Ljava/lang/String;", "clear", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Lf70/o0;Lof/a;)V", "Ldf/n;", "lookupAddress", "h", "(Ldf/n;)Z", "query", "A", "Y", m20.a.f49005b, "q", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "T0", "Lue/f;", "update", "a", "(Lz30/l;)V", "y", "X", "b1", "(Lue/h;)V", "l", "F", "t", "o", "T", "listener", "M", "Lne/b;", "a0", "Ldf/e;", "addressLookupCallback", "n", "(Ldf/e;)V", "options", "v", "(Ljava/util/List;)V", "Ldf/f;", "addressLookupResult", "u", "(Ldf/f;)V", "isAvailable", "c0", "(Z)V", "didDisplay", "V", StatusResponse.RESULT_CODE, "pan", "expiryMonth", "expiryYear", "G", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "f", "Lef/v;", "b", "Lkf/f;", "c", "Lue/d;", "v0", "()Lue/d;", "d", "Lcom/adyen/checkout/components/core/PaymentMethod;", "e", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lff/b;", "g", "Lnl/a;", "Lqe/c;", "i", "Lte/d;", "j", "Lbg/b;", "k", "Lbg/c;", "Lol/w;", "m", "Lol/c;", "Lte/b;", "Lwe/i;", "p", "Lmf/d;", "Lue/f;", "inputData", "Ljava/lang/String;", "publicKey", "Li70/b0;", "x", "Li70/b0;", "_outputDataFlow", "Li70/g;", "outputDataFlow", "Ll30/m;", "b0", "addressOutputDataFlow", "B", "_componentStateFlow", "C", "w0", "componentStateFlow", "Lh70/g;", "Lcom/adyen/checkout/core/exception/CheckoutException;", m20.a.f49006c, "Lh70/g;", "exceptionChannel", "E", "w", "exceptionFlow", "Lf70/o0;", "_coroutineScope", "Lol/j;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "_viewFlow", "viewFlow", "C0", "submitFlow", "Lol/v;", "N", "z", "uiStateFlow", "Lol/u;", "Q", "uiEventFlow", "Lz30/l;", "onBinValueListener", "onBinLookupListener", "x0", "()Lf70/o0;", "Lol/a;", "()Lol/a;", "addressDelegate", "addressLookupErrorPopupFlow", "Lpl/e;", "W", "addressLookupStateFlow", "addressLookupSubmitFlow", "J", "()Lpl/f;", "addressOutputData", "()Lue/h;", "Z", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f implements te.c, ol.c {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final l30.m addressOutputDataFlow;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final b0<CardComponentState> _componentStateFlow;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final i70.g<CardComponentState> componentStateFlow;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final h70.g<CheckoutException> exceptionChannel;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final i70.g<CheckoutException> exceptionFlow;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private o0 _coroutineScope;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final b0<ol.j> _viewFlow;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final i70.g<ol.j> viewFlow;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final i70.g<CardComponentState> submitFlow;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final i70.g<v> uiStateFlow;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final i70.g<u> uiEventFlow;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private z30.l<? super String, j0> onBinValueListener;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private z30.l<? super List<BinLookupData>, j0> onBinLookupListener;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ef.v observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final kf.f publicKeyRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final CardComponentParams componentParams;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final PaymentMethod paymentMethod;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final nl.a addressRepository;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final qe.c detectCardTypeRepository;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final te.d cardValidationMapper;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final bg.b cardEncryptor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final bg.c genericEncryptor;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final w<CardComponentState> submitHandler;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final ol.c addressLookupDelegate;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final te.b cardConfigDataGenerator;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final we.i dualBrandedCardHandler;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final CardInputData inputData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private String publicKey;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final b0<CardOutputData> _outputDataFlow;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final i70.g<CardOutputData> outputDataFlow;

    /* JADX INFO: compiled from: DefaultCardDelegate.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f73599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f73600b;

        static {
            int[] iArr = new int[Brand.d.values().length];
            try {
                iArr[Brand.d.OPTIONAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Brand.d.HIDDEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Brand.d.REQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f73599a = iArr;
            int[] iArr2 = new int[ue.b.values().length];
            try {
                iArr2[ue.b.ALWAYS_SHOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ue.b.HIDE_FIRST.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ue.b.ALWAYS_HIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f73600b = iArr2;
        }
    }

    /* JADX INFO: compiled from: DefaultCardDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Li70/p0;", "Lpl/f;", "a", "()Li70/p0;"}, k = 3, mv = {1, 9, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.a<p0<? extends AddressOutputData>> {

        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements i70.g<AddressOutputData> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.g f73602a;

            /* JADX INFO: renamed from: te.f$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C1099a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ i70.h f73603a;

                /* JADX INFO: renamed from: te.f$c$a$a$a, reason: collision with other inner class name */
                @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.DefaultCardDelegate$addressOutputDataFlow$2$invoke$$inlined$map$1$2", f = "DefaultCardDelegate.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                public static final class C1100a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f73604a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f73605b;

                    public C1100a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f73604a = obj;
                        this.f73605b |= Integer.MIN_VALUE;
                        return C1099a.this.emit(null, this);
                    }
                }

                public C1099a(i70.h hVar) {
                    this.f73603a = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // i70.h
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof te.f.c.a.C1099a.C1100a
                        if (r0 == 0) goto L13
                        r0 = r6
                        te.f$c$a$a$a r0 = (te.f.c.a.C1099a.C1100a) r0
                        int r1 = r0.f73605b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f73605b = r1
                        goto L18
                    L13:
                        te.f$c$a$a$a r0 = new te.f$c$a$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f73604a
                        java.lang.Object r1 = q30.b.f()
                        int r2 = r0.f73605b
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        l30.v.b(r6)
                        goto L45
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        l30.v.b(r6)
                        i70.h r6 = r4.f73603a
                        ue.h r5 = (ue.CardOutputData) r5
                        pl.f r5 = r5.getAddressState()
                        r0.f73605b = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L45
                        return r1
                    L45:
                        l30.j0 r5 = l30.j0.f45804a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: te.f.c.a.C1099a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public a(i70.g gVar) {
                this.f73602a = gVar;
            }

            @Override // i70.g
            public Object collect(i70.h<? super AddressOutputData> hVar, Continuation continuation) {
                Object objCollect = this.f73602a.collect(new C1099a(hVar), continuation);
                return objCollect == q30.b.f() ? objCollect : j0.f45804a;
            }
        }

        c() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p0<AddressOutputData> invoke() {
            return i70.i.V(new a(f.this.c()), f.this.x0(), l0.INSTANCE.d(), f.this.b().getAddressState());
        }
    }

    /* JADX INFO: compiled from: DefaultCardDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.DefaultCardDelegate$fetchPublicKey$2", f = "DefaultCardDelegate.kt", l = {219}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f73608b;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = f.this.new d(continuation);
            dVar.f73608b = obj;
            return dVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            o0 o0Var;
            Object value;
            Object objF = q30.b.f();
            int i11 = this.f73607a;
            if (i11 == 0) {
                l30.v.b(obj);
                o0 o0Var2 = (o0) this.f73608b;
                kf.f fVar = f.this.publicKeyRepository;
                Environment environment = f.this.getComponentParams().getEnvironment();
                String clientKey = f.this.getComponentParams().getClientKey();
                this.f73608b = o0Var2;
                this.f73607a = 1;
                Object objA = fVar.a(environment, clientKey, this);
                if (objA == objF) {
                    return objF;
                }
                o0Var = o0Var2;
                value = objA;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o0Var = (o0) this.f73608b;
                l30.v.b(obj);
                value = ((l30.u) obj).getValue();
            }
            f fVar2 = f.this;
            Throwable thE = l30.u.e(value);
            if (thE == null) {
                String str = (String) value;
                sf.a aVar = sf.a.DEBUG;
                b.Companion companion = sf.b.INSTANCE;
                if (companion.a().b(aVar)) {
                    String name = o0Var.getClass().getName();
                    s.f(name);
                    String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC1.length() != 0) {
                        name = x60.r.I0(strC1, "Kt");
                    }
                    companion.a().a(aVar, "CO." + name, "Public key fetched", null);
                }
                fVar2.publicKey = str;
                fVar2.b1(fVar2.b());
            } else {
                sf.a aVar2 = sf.a.ERROR;
                b.Companion companion2 = sf.b.INSTANCE;
                if (companion2.a().b(aVar2)) {
                    String name2 = o0Var.getClass().getName();
                    s.f(name2);
                    String strC12 = x60.r.c1(x60.r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC12.length() != 0) {
                        name2 = x60.r.I0(strC12, "Kt");
                    }
                    companion2.a().a(aVar2, "CO." + name2, "Unable to fetch public key", null);
                }
                ff.j jVar = ff.j.f30326a;
                String type = fVar2.paymentMethod.getType();
                if (type == null) {
                    type = "";
                }
                fVar2.analyticsManager.b(ff.j.f(jVar, type, ff.i.API_PUBLIC_KEY, null, null, 12, null));
                fVar2.exceptionChannel.a(new ComponentException("Unable to fetch publicKey.", thE));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultCardDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.DefaultCardDelegate$getTrackedSubmitFlow$1", f = "DefaultCardDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lne/d;", "it", "Ll30/j0;", "<anonymous>", "(Lne/d;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<CardComponentState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73610a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CardComponentState cardComponentState, Continuation<? super j0> continuation) {
            return ((e) create(cardComponentState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return f.this.new e(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f73610a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            ff.j jVar = ff.j.f30326a;
            String type = f.this.paymentMethod.getType();
            if (type == null) {
                type = "";
            }
            f.this.analyticsManager.b(jVar.k(type));
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: te.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultCardDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lof/a;", "Ll30/j0;", "a", "(Lof/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class C1101f extends kotlin.jvm.internal.u implements z30.l<AddressInputModel, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C1101f f73612b = new C1101f();

        C1101f() {
            super(1);
        }

        public final void a(AddressInputModel updateAddressInputData) {
            s.i(updateAddressInputData, "$this$updateAddressInputData");
            updateAddressInputData.j();
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AddressInputModel addressInputModel) {
            a(addressInputModel);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultCardDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.DefaultCardDelegate$initialize$1", f = "DefaultCardDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lof/a;", "it", "Ll30/j0;", "<anonymous>", "(Lof/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<AddressInputModel, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f73614b;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AddressInputModel addressInputModel, Continuation<? super j0> continuation) {
            return ((g) create(addressInputModel, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            g gVar = f.this.new g(continuation);
            gVar.f73614b = obj;
            return gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f73613a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            AddressInputModel addressInputModel = (AddressInputModel) this.f73614b;
            f.this._viewFlow.a(a.b.f73566b);
            f.this.inputData.getAddress().l(addressInputModel);
            f.d1(f.this, null, null, null, 7, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultCardDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lue/f;", "Ll30/j0;", "a", "(Lue/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class h extends kotlin.jvm.internal.u implements z30.l<CardInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f73616b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Integer f73617c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Integer f73618d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(String str, Integer num, Integer num2) {
            super(1);
            this.f73616b = str;
            this.f73617c = num;
            this.f73618d = num2;
        }

        public final void a(CardInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            String str = this.f73616b;
            if (str != null) {
                updateInputData.l(str);
            }
            Integer num = this.f73617c;
            if (num == null || this.f73618d == null) {
                return;
            }
            updateInputData.m(wf.a.a(num.toString(), this.f73618d.toString()));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CardInputData cardInputData) {
            a(cardInputData);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultCardDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.DefaultCardDelegate$subscribeToCountryList$1", f = "DefaultCardDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/adyen/checkout/ui/core/internal/data/model/AddressItem;", "countries", "Ll30/j0;", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {1, 9, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements z30.p<List<? extends AddressItem>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f73620b;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<AddressItem> list, Continuation<? super j0> continuation) {
            return ((i) create(list, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            i iVar = f.this.new i(continuation);
            iVar.f73620b = obj;
            return iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f73619a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            List<AddressItem> list = (List) this.f73620b;
            f fVar = f.this;
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            Object obj2 = null;
            if (companion.a().b(aVar)) {
                String name = fVar.getClass().getName();
                s.f(name);
                String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = x60.r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar, "CO." + name, "New countries emitted - countries: " + list.size(), null);
            }
            List<AddressListItem> listB = rl.a.f65948a.b(f.this.getComponentParams().getShopperLocale(), f.this.getComponentParams().getAddressParams(), list);
            Iterator<T> it = listB.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((AddressListItem) next).getSelected()) {
                    obj2 = next;
                    break;
                }
            }
            AddressListItem addressListItem = (AddressListItem) obj2;
            if (addressListItem != null) {
                f fVar2 = f.this;
                fVar2.inputData.getAddress().o(addressListItem.getCode());
                fVar2.inputData.getAddress().p(addressListItem.getName());
                fVar2.V0(addressListItem.getCode());
            }
            f.d1(f.this, null, listB, null, 5, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j implements i70.g<List<? extends CardBrand>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f73622a;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.h f73623a;

            /* JADX INFO: renamed from: te.f$j$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.DefaultCardDelegate$subscribeToDetectedCardTypes$$inlined$map$1$2", f = "DefaultCardDelegate.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C1102a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f73624a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f73625b;

                public C1102a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f73624a = obj;
                    this.f73625b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(i70.h hVar) {
                this.f73623a = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof te.f.j.a.C1102a
                    if (r0 == 0) goto L13
                    r0 = r9
                    te.f$j$a$a r0 = (te.f.j.a.C1102a) r0
                    int r1 = r0.f73625b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f73625b = r1
                    goto L18
                L13:
                    te.f$j$a$a r0 = new te.f$j$a$a
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.f73624a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f73625b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    l30.v.b(r9)
                    goto L8a
                L29:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L31:
                    l30.v.b(r9)
                    i70.h r9 = r7.f73623a
                    java.util.List r8 = (java.util.List) r8
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r2.<init>()
                    java.util.Iterator r8 = r8.iterator()
                L41:
                    boolean r4 = r8.hasNext()
                    if (r4 == 0) goto L5e
                    java.lang.Object r4 = r8.next()
                    r5 = r4
                    com.adyen.checkout.card.internal.data.model.a r5 = (com.adyen.checkout.card.internal.data.model.DetectedCardType) r5
                    boolean r6 = r5.getIsReliable()
                    if (r6 == 0) goto L41
                    boolean r5 = r5.getIsSupported()
                    if (r5 == 0) goto L41
                    r2.add(r4)
                    goto L41
                L5e:
                    java.util.ArrayList r8 = new java.util.ArrayList
                    r4 = 10
                    int r4 = kotlin.collections.u.y(r2, r4)
                    r8.<init>(r4)
                    java.util.Iterator r2 = r2.iterator()
                L6d:
                    boolean r4 = r2.hasNext()
                    if (r4 == 0) goto L81
                    java.lang.Object r4 = r2.next()
                    com.adyen.checkout.card.internal.data.model.a r4 = (com.adyen.checkout.card.internal.data.model.DetectedCardType) r4
                    sf.c r4 = r4.getCardBrand()
                    r8.add(r4)
                    goto L6d
                L81:
                    r0.f73625b = r3
                    java.lang.Object r8 = r9.emit(r8, r0)
                    if (r8 != r1) goto L8a
                    return r1
                L8a:
                    l30.j0 r8 = l30.j0.f45804a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: te.f.j.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public j(i70.g gVar) {
            this.f73622a = gVar;
        }

        @Override // i70.g
        public Object collect(i70.h<? super List<? extends CardBrand>> hVar, Continuation continuation) {
            Object objCollect = this.f73622a.collect(new a(hVar), continuation);
            return objCollect == q30.b.f() ? objCollect : j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultCardDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.DefaultCardDelegate$subscribeToDetectedCardTypes$1", f = "DefaultCardDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/adyen/checkout/card/internal/data/model/a;", "detectedCardTypes", "Ll30/j0;", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {1, 9, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements z30.p<List<? extends DetectedCardType>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f73628b;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<DetectedCardType> list, Continuation<? super j0> continuation) {
            return ((k) create(list, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            k kVar = f.this.new k(continuation);
            kVar.f73628b = obj;
            return kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            z30.l lVar;
            q30.b.f();
            if (this.f73627a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            List list = (List) this.f73628b;
            f fVar = f.this;
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = fVar.getClass().getName();
                s.f(name);
                String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = x60.r.I0(strC1, "Kt");
                }
                String str = "CO." + name;
                sf.b bVarA = companion.a();
                ArrayList arrayList = new ArrayList(kotlin.collections.u.y(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((DetectedCardType) it.next()).getCardBrand());
                }
                DetectedCardType detectedCardType = (DetectedCardType) kotlin.collections.u.u0(list);
                bVarA.a(aVar, str, "New detected card types emitted - detectedCardTypes: " + arrayList + " - isReliable: " + (detectedCardType != null ? kotlin.coroutines.jvm.internal.b.a(detectedCardType.getIsReliable()) : null), null);
            }
            if (!s.e(list, f.this.b().f()) && (lVar = f.this.onBinLookupListener) != null) {
                ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(we.a.a((DetectedCardType) it2.next()));
                }
                lVar.invoke(arrayList2);
            }
            f.d1(f.this, list, null, null, 6, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultCardDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.DefaultCardDelegate$subscribeToDetectedCardTypes$3", f = "DefaultCardDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lsf/c;", "it", "Ll30/j0;", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {1, 9, 0})
    static final class l extends kotlin.coroutines.jvm.internal.m implements z30.p<List<? extends CardBrand>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73630a;

        l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<CardBrand> list, Continuation<? super j0> continuation) {
            return ((l) create(list, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return f.this.new l(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f73630a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            f.this.inputData.s(null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class m implements i70.g<CardBrand> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f73632a;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.h f73633a;

            /* JADX INFO: renamed from: te.f$m$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.DefaultCardDelegate$subscribeToDualBrandedAnalyticsEvents$$inlined$map$1$2", f = "DefaultCardDelegate.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C1103a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f73634a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f73635b;

                public C1103a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f73634a = obj;
                    this.f73635b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(i70.h hVar) {
                this.f73633a = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof te.f.m.a.C1103a
                    if (r0 == 0) goto L13
                    r0 = r6
                    te.f$m$a$a r0 = (te.f.m.a.C1103a) r0
                    int r1 = r0.f73635b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f73635b = r1
                    goto L18
                L13:
                    te.f$m$a$a r0 = new te.f$m$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f73634a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f73635b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    l30.v.b(r6)
                    goto L4d
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    l30.v.b(r6)
                    i70.h r6 = r4.f73633a
                    ue.h r5 = (ue.CardOutputData) r5
                    ue.i r5 = r5.getDualBrandData()
                    if (r5 == 0) goto L43
                    sf.c r5 = r5.getSelectedBrand()
                    goto L44
                L43:
                    r5 = 0
                L44:
                    r0.f73635b = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L4d
                    return r1
                L4d:
                    l30.j0 r5 = l30.j0.f45804a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: te.f.m.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public m(i70.g gVar) {
            this.f73632a = gVar;
        }

        @Override // i70.g
        public Object collect(i70.h<? super CardBrand> hVar, Continuation continuation) {
            Object objCollect = this.f73632a.collect(new a(hVar), continuation);
            return objCollect == q30.b.f() ? objCollect : j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class n implements i70.g<List<? extends String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f73637a;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.h f73638a;

            /* JADX INFO: renamed from: te.f$n$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.DefaultCardDelegate$subscribeToDualBrandedAnalyticsEvents$$inlined$map$2$2", f = "DefaultCardDelegate.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C1104a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f73639a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f73640b;

                public C1104a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f73639a = obj;
                    this.f73640b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(i70.h hVar) {
                this.f73638a = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof te.f.n.a.C1104a
                    if (r0 == 0) goto L13
                    r0 = r7
                    te.f$n$a$a r0 = (te.f.n.a.C1104a) r0
                    int r1 = r0.f73640b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f73640b = r1
                    goto L18
                L13:
                    te.f$n$a$a r0 = new te.f$n$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f73639a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f73640b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    l30.v.b(r7)
                    goto L75
                L29:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L31:
                    l30.v.b(r7)
                    i70.h r7 = r5.f73638a
                    ue.h r6 = (ue.CardOutputData) r6
                    ue.i r6 = r6.getDualBrandData()
                    if (r6 == 0) goto L6b
                    java.util.List r6 = r6.a()
                    if (r6 == 0) goto L6b
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r4 = 10
                    int r4 = kotlin.collections.u.y(r6, r4)
                    r2.<init>(r4)
                    java.util.Iterator r6 = r6.iterator()
                L53:
                    boolean r4 = r6.hasNext()
                    if (r4 == 0) goto L6c
                    java.lang.Object r4 = r6.next()
                    ue.c r4 = (ue.CardBrandItem) r4
                    sf.c r4 = r4.getBrand()
                    java.lang.String r4 = r4.getTxVariant()
                    r2.add(r4)
                    goto L53
                L6b:
                    r2 = 0
                L6c:
                    r0.f73640b = r3
                    java.lang.Object r6 = r7.emit(r2, r0)
                    if (r6 != r1) goto L75
                    return r1
                L75:
                    l30.j0 r6 = l30.j0.f45804a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: te.f.n.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public n(i70.g gVar) {
            this.f73637a = gVar;
        }

        @Override // i70.g
        public Object collect(i70.h<? super List<? extends String>> hVar, Continuation continuation) {
            Object objCollect = this.f73637a.collect(new a(hVar), continuation);
            return objCollect == q30.b.f() ? objCollect : j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class o implements i70.g<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f73642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f73643b;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.h f73644a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f f73645b;

            /* JADX INFO: renamed from: te.f$o$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.DefaultCardDelegate$subscribeToDualBrandedAnalyticsEvents$$inlined$map$3$2", f = "DefaultCardDelegate.kt", l = {50}, m = "emit")
            @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C1105a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f73646a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f73647b;

                public C1105a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f73646a = obj;
                    this.f73647b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(i70.h hVar, f fVar) {
                this.f73644a = hVar;
                this.f73645b = fVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r19, kotlin.coroutines.Continuation r20) {
                /*
                    Method dump skipped, instruction units count: 269
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: te.f.o.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public o(i70.g gVar, f fVar) {
            this.f73642a = gVar;
            this.f73643b = fVar;
        }

        @Override // i70.g
        public Object collect(i70.h<? super j0> hVar, Continuation continuation) {
            Object objCollect = this.f73642a.collect(new a(hVar, this.f73643b), continuation);
            return objCollect == q30.b.f() ? objCollect : j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultCardDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.DefaultCardDelegate$subscribeToDualBrandedAnalyticsEvents$2", f = "DefaultCardDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lsf/c;", "Lcom/adyen/checkout/card/CardBrand;", "brand", "Ll30/j0;", "<anonymous>", "(Lsf/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class p extends kotlin.coroutines.jvm.internal.m implements z30.p<CardBrand, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73649a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f73650b;

        p(Continuation<? super p> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CardBrand cardBrand, Continuation<? super j0> continuation) {
            return ((p) create(cardBrand, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            p pVar = f.this.new p(continuation);
            pVar.f73650b = obj;
            return pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f73649a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            CardBrand cardBrand = (CardBrand) this.f73650b;
            if (f.this.inputData.getSelectedCardBrand() != null) {
                ff.j jVar = ff.j.f30326a;
                String type = f.this.paymentMethod.getType();
                if (type == null) {
                    type = "";
                }
                f.this.analyticsManager.b(ff.j.j(jVar, type, "dual_brand_button", null, cardBrand.getTxVariant(), 4, null));
                f fVar = f.this;
                sf.a aVar = sf.a.DEBUG;
                b.Companion companion = sf.b.INSTANCE;
                if (companion.a().b(aVar)) {
                    String name = fVar.getClass().getName();
                    s.f(name);
                    String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC1.length() != 0) {
                        name = x60.r.I0(strC1, "Kt");
                    }
                    sf.b bVarA = companion.a();
                    bVarA.a(aVar, "CO." + name, "brand selection changed: " + cardBrand.getTxVariant(), null);
                }
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultCardDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.DefaultCardDelegate$subscribeToStatesList$1", f = "DefaultCardDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/adyen/checkout/ui/core/internal/data/model/AddressItem;", "states", "Ll30/j0;", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {1, 9, 0})
    static final class q extends kotlin.coroutines.jvm.internal.m implements z30.p<List<? extends AddressItem>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f73653b;

        q(Continuation<? super q> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<AddressItem> list, Continuation<? super j0> continuation) {
            return ((q) create(list, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            q qVar = f.this.new q(continuation);
            qVar.f73653b = obj;
            return qVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f73652a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            List<AddressItem> list = (List) this.f73653b;
            f fVar = f.this;
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = fVar.getClass().getName();
                s.f(name);
                String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = x60.r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar, "CO." + name, "New states emitted - states: " + list.size(), null);
            }
            f.d1(f.this, null, null, rl.a.f65948a.c(list), 3, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultCardDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lue/f;", "Ll30/j0;", "a", "(Lue/f;)V"}, k = 3, mv = {1, 9, 0})
    static final class r extends kotlin.jvm.internal.u implements z30.l<CardInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<AddressInputModel, j0> f73655b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        r(z30.l<? super AddressInputModel, j0> lVar) {
            super(1);
            this.f73655b = lVar;
        }

        public final void a(CardInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            this.f73655b.invoke(updateInputData.getAddress());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CardInputData cardInputData) {
            a(cardInputData);
            return j0.f45804a;
        }
    }

    public f(ef.v observerRepository, kf.f publicKeyRepository, CardComponentParams componentParams, PaymentMethod paymentMethod, OrderRequest orderRequest, ff.b analyticsManager, nl.a addressRepository, qe.c detectCardTypeRepository, te.d cardValidationMapper, bg.b cardEncryptor, bg.c genericEncryptor, w<CardComponentState> submitHandler, ol.c addressLookupDelegate, te.b cardConfigDataGenerator, we.i dualBrandedCardHandler, mf.d sdkDataProvider) {
        s.i(observerRepository, "observerRepository");
        s.i(publicKeyRepository, "publicKeyRepository");
        s.i(componentParams, "componentParams");
        s.i(paymentMethod, "paymentMethod");
        s.i(analyticsManager, "analyticsManager");
        s.i(addressRepository, "addressRepository");
        s.i(detectCardTypeRepository, "detectCardTypeRepository");
        s.i(cardValidationMapper, "cardValidationMapper");
        s.i(cardEncryptor, "cardEncryptor");
        s.i(genericEncryptor, "genericEncryptor");
        s.i(submitHandler, "submitHandler");
        s.i(addressLookupDelegate, "addressLookupDelegate");
        s.i(cardConfigDataGenerator, "cardConfigDataGenerator");
        s.i(dualBrandedCardHandler, "dualBrandedCardHandler");
        s.i(sdkDataProvider, "sdkDataProvider");
        this.observerRepository = observerRepository;
        this.publicKeyRepository = publicKeyRepository;
        this.componentParams = componentParams;
        this.paymentMethod = paymentMethod;
        this.order = orderRequest;
        this.analyticsManager = analyticsManager;
        this.addressRepository = addressRepository;
        this.detectCardTypeRepository = detectCardTypeRepository;
        this.cardValidationMapper = cardValidationMapper;
        this.cardEncryptor = cardEncryptor;
        this.genericEncryptor = genericEncryptor;
        this.submitHandler = submitHandler;
        this.addressLookupDelegate = addressLookupDelegate;
        this.cardConfigDataGenerator = cardConfigDataGenerator;
        this.dualBrandedCardHandler = dualBrandedCardHandler;
        this.sdkDataProvider = sdkDataProvider;
        this.inputData = new CardInputData(null, null, null, null, null, null, null, null, null, false, null, null, 4095, null);
        b0<CardOutputData> b0VarA = r0.a(r0(this, null, null, null, 7, null));
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        this.addressOutputDataFlow = l30.n.b(new c());
        b0<CardComponentState> b0VarA2 = r0.a(p0(this, null, 1, null));
        this._componentStateFlow = b0VarA2;
        this.componentStateFlow = b0VarA2;
        h70.g<CheckoutException> gVarA = pf.c.a();
        this.exceptionChannel = gVarA;
        this.exceptionFlow = i70.i.S(gVarA);
        b0<ol.j> b0VarA3 = r0.a(a.b.f73566b);
        this._viewFlow = b0VarA3;
        this.viewFlow = b0VarA3;
        this.submitFlow = D0();
        this.uiStateFlow = submitHandler.f();
        this.uiEventFlow = submitHandler.e();
    }

    private final List<InstallmentModel> A0(InstallmentParams installmentParams, CardBrand cardBrand, boolean isCardTypeReliable) {
        return s.e(y0(), "debit") ? kotlin.collections.u.n() : we.j.f84102a.f(installmentParams, cardBrand, isCardTypeReliable);
    }

    private final int B0(String input) {
        return input.length() > 6 ? ne.m.f52592v : ne.m.f52589s;
    }

    private final i70.g<CardComponentState> D0() {
        return i70.i.P(this.submitHandler.d(), new e(null));
    }

    private final void E0(o0 coroutineScope) {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = f.class.getName();
            s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "initializeAnalytics", null);
        }
        this.analyticsManager.d(this, coroutineScope);
        ff.j jVar = ff.j.f30326a;
        String type = this.paymentMethod.getType();
        if (type == null) {
            type = "";
        }
        this.analyticsManager.b(ff.j.h(jVar, type, null, null, this.cardConfigDataGenerator.a(getComponentParams(), false), 6, null));
    }

    private final boolean F0(ol.b addressFormUIState) {
        return rl.a.f65948a.d(addressFormUIState);
    }

    private final boolean G0(List<CardListItem> cardBrands, List<DetectedCardType> detectedCardTypes) {
        return !cardBrands.isEmpty() && detectedCardTypes.isEmpty() && s.e(this.paymentMethod.getType(), CardPaymentMethod.PAYMENT_METHOD_TYPE);
    }

    private final boolean H0(ue.j cvcUIState) {
        return cvcUIState == ue.j.HIDDEN;
    }

    static /* synthetic */ boolean I0(f fVar, ue.j jVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            jVar = fVar.b().getCvcUIState();
        }
        return fVar.H0(jVar);
    }

    private final boolean J0() {
        return getComponentParams().getIsHolderNameRequired();
    }

    private final boolean K0(CardOutputData cardOutputData) {
        return !cardOutputData.l().isEmpty();
    }

    private final boolean L0() {
        return getComponentParams().getKcpAuthVisibility() == ne.i.SHOW;
    }

    private final boolean M0() {
        return getComponentParams().getSocialSecurityNumberVisibility() == ne.o.SHOW;
    }

    private final ue.j N0(DetectedCardType detectedCardType) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = f.class.getName();
            s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            String str = "CO." + name;
            companion.a().a(aVar, str, "makeCvcUIState: " + (detectedCardType != null ? detectedCardType.getCvcPolicy() : null), null);
        }
        if (detectedCardType == null || !detectedCardType.getIsReliable()) {
            int i11 = b.f73600b[getComponentParams().getCvcVisibility().ordinal()];
            if (i11 == 1) {
                return ue.j.REQUIRED;
            }
            if (i11 == 2) {
                return ue.j.HIDDEN;
            }
            if (i11 == 3) {
                return ue.j.HIDDEN;
            }
            throw new NoWhenBranchMatchedException();
        }
        int i12 = b.f73600b[getComponentParams().getCvcVisibility().ordinal()];
        if (i12 == 1) {
            int i13 = b.f73599a[detectedCardType.getCvcPolicy().ordinal()];
            return i13 != 1 ? i13 != 2 ? ue.j.REQUIRED : ue.j.HIDDEN : ue.j.OPTIONAL;
        }
        if (i12 == 2) {
            int i14 = b.f73599a[detectedCardType.getCvcPolicy().ordinal()];
            return i14 != 1 ? i14 != 3 ? ue.j.HIDDEN : ue.j.REQUIRED : ue.j.OPTIONAL;
        }
        if (i12 == 3) {
            return ue.j.HIDDEN;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final ue.j O0(Brand.d expiryDatePolicy) {
        int i11 = expiryDatePolicy == null ? -1 : b.f73599a[expiryDatePolicy.ordinal()];
        return i11 != 1 ? i11 != 2 ? ue.j.REQUIRED : ue.j.HIDDEN : ue.j.OPTIONAL;
    }

    private final FieldState<InstallmentModel> P0(InstallmentModel installmentModel) {
        return new FieldState<>(installmentModel, t.b.f58004a);
    }

    private final PaymentComponentData<CardPaymentMethod> Q0(CardPaymentMethod cardPaymentMethod, CardOutputData stateOutputData) {
        PaymentComponentData<CardPaymentMethod> paymentComponentData = new PaymentComponentData<>(cardPaymentMethod, this.order, getComponentParams().getAmount(), W0() ? Boolean.valueOf(stateOutputData.getShouldStorePaymentMethod()) : null, getComponentParams().getShopperReference(), null, null, null, null, null, null, null, null, null, 16352, null);
        if (M0()) {
            paymentComponentData.setSocialSecurityNumber(stateOutputData.t().b());
        }
        if (F0(stateOutputData.getAddressUIState())) {
            paymentComponentData.setBillingAddress(rl.a.f65948a.e(stateOutputData.getAddressState(), stateOutputData.getAddressUIState()));
        }
        if (K0(stateOutputData)) {
            paymentComponentData.setInstallments(we.j.f84102a.e(stateOutputData.m().b()));
        }
        return paymentComponentData;
    }

    private final CardComponentState R0(EncryptedCard encryptedCard, CardOutputData stateOutputData, String cardNumber, CardBrand firstCardBrand, String binValue) {
        sf.a aVar;
        sf.b bVarA;
        StringBuilder sb2;
        String sDKVersion;
        sf.a aVar2;
        sf.b bVarA2;
        StringBuilder sb3;
        j0 j0Var;
        mf.d dVar = this.sdkDataProvider;
        String sDKVersion2 = null;
        try {
            sDKVersion = ThreeDS2Service.INSTANCE.getSDKVersion();
        } catch (ClassNotFoundException e11) {
            e = e11;
            aVar = sf.a.WARN;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                bVarA = companion.a();
                sb2 = new StringBuilder();
                sb2.append("CO.");
                sb2.append("runCompileOnly");
                bVarA.a(aVar, sb2.toString(), "Class not found. Are you missing a dependency?", e);
            }
            sDKVersion = null;
        } catch (NoClassDefFoundError e12) {
            e = e12;
            aVar = sf.a.WARN;
            b.Companion companion2 = sf.b.INSTANCE;
            if (companion2.a().b(aVar)) {
                bVarA = companion2.a();
                sb2 = new StringBuilder();
                sb2.append("CO.");
                sb2.append("runCompileOnly");
                bVarA.a(aVar, sb2.toString(), "Class not found. Are you missing a dependency?", e);
            }
            sDKVersion = null;
        }
        CardPaymentMethod cardPaymentMethod = new CardPaymentMethod(CardPaymentMethod.PAYMENT_METHOD_TYPE, this.analyticsManager.a(), dVar.a(sDKVersion), null, null, null, null, null, null, null, null, null, null, null, 16376, null);
        cardPaymentMethod.setEncryptedCardNumber(encryptedCard.getEncryptedCardNumber());
        cardPaymentMethod.setEncryptedExpiryMonth(encryptedCard.getEncryptedExpiryMonth());
        cardPaymentMethod.setEncryptedExpiryYear(encryptedCard.getEncryptedExpiryYear());
        if (!I0(this, null, 1, null)) {
            cardPaymentMethod.setEncryptedSecurityCode(encryptedCard.getEncryptedSecurityCode());
        }
        if (J0()) {
            cardPaymentMethod.setHolderName(stateOutputData.j().b());
        }
        if (L0()) {
            String str = this.publicKey;
            if (str != null) {
                cardPaymentMethod.setEncryptedPassword(this.genericEncryptor.a("password", stateOutputData.p().b(), str));
                j0Var = j0.f45804a;
            } else {
                j0Var = null;
            }
            if (j0Var == null) {
                throw new CheckoutException("Encryption failed because public key cannot be found.", null, 2, null);
            }
            cardPaymentMethod.setTaxNumber(stateOutputData.o().b());
        }
        cardPaymentMethod.setBrand(t0(stateOutputData.f(), stateOutputData.getDualBrandData()));
        cardPaymentMethod.setFundingSource(y0());
        try {
            sDKVersion2 = ThreeDS2Service.INSTANCE.getSDKVersion();
        } catch (ClassNotFoundException e13) {
            e = e13;
            aVar2 = sf.a.WARN;
            b.Companion companion3 = sf.b.INSTANCE;
            if (companion3.a().b(aVar2)) {
                bVarA2 = companion3.a();
                sb3 = new StringBuilder();
                sb3.append("CO.");
                sb3.append("runCompileOnly");
                bVarA2.a(aVar2, sb3.toString(), "Class not found. Are you missing a dependency?", e);
            }
        } catch (NoClassDefFoundError e14) {
            e = e14;
            aVar2 = sf.a.WARN;
            b.Companion companion4 = sf.b.INSTANCE;
            if (companion4.a().b(aVar2)) {
                bVarA2 = companion4.a();
                sb3 = new StringBuilder();
                sb3.append("CO.");
                sb3.append("runCompileOnly");
                bVarA2.a(aVar2, sb3.toString(), "Class not found. Are you missing a dependency?", e);
            }
        }
        cardPaymentMethod.setThreeDS2SdkVersion(sDKVersion2);
        return new CardComponentState(Q0(cardPaymentMethod, stateOutputData), true, true, firstCardBrand, binValue, x60.r.s1(cardNumber, 4));
    }

    private final void S0() {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = f.class.getName();
            s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onInputDataChanged", null);
        }
        this.detectCardTypeRepository.a(this.inputData.getCardNumber(), this.publicKey, getComponentParams().n(), getComponentParams().getClientKey(), x0(), this.paymentMethod.getType());
        V0(this.inputData.getAddress().getCountry());
    }

    private final void U0() {
        this.addressRepository.a(getComponentParams().getShopperLocale(), x0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V0(String countryCode) {
        this.addressRepository.d(getComponentParams().getShopperLocale(), countryCode, x0());
    }

    private final boolean W0() {
        return getComponentParams().getIsStorePaymentFieldVisible();
    }

    private final void X0() {
        i70.i.K(i70.i.P(i70.i.q(this.addressRepository.b()), new i(null)), x0());
    }

    private final void Y0() {
        i70.i.K(i70.i.P(i70.i.q(new j(i70.i.P(this.detectCardTypeRepository.b(), new k(null)))), new l(null)), x0());
    }

    private final void Z0() {
        i70.i.K(i70.i.P(i70.i.q(i70.i.A(new m(c()))), new p(null)), x0());
        i70.i.K(new o(i70.i.q(i70.i.A(new n(c()))), this), x0());
    }

    private final void a1() {
        i70.i.K(i70.i.P(i70.i.q(this.addressRepository.c()), new q(null)), x0());
    }

    private final void c1(List<DetectedCardType> detectedCardTypes, List<AddressListItem> countryOptions, List<AddressListItem> stateOptions) {
        CardOutputData cardOutputDataQ0 = q0(detectedCardTypes, countryOptions, stateOptions);
        this._outputDataFlow.a(cardOutputDataQ0);
        b1(cardOutputDataQ0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void d1(f fVar, List list, List list2, List list3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = fVar.b().f();
        }
        if ((i11 & 2) != 0) {
            list2 = fVar.b().getAddressState().e();
        }
        if ((i11 & 4) != 0) {
            list3 = fVar.b().getAddressState().h();
        }
        fVar.c1(list, list2, list3);
    }

    private final AddressOutputData e1(AddressInputModel addressInputModel, ol.b addressFormUIState, DetectedCardType detectedCardType, List<AddressListItem> countryOptions, List<AddressListItem> stateOptions) {
        CardBrand cardBrand;
        return rl.b.f65950a.c(addressInputModel, addressFormUIState, countryOptions, stateOptions, we.b.f84092a.a(getComponentParams().getAddressParams(), (detectedCardType == null || (cardBrand = detectedCardType.getCardBrand()) == null) ? null : cardBrand.getTxVariant()));
    }

    private final FieldState<String> f1(String cardNumber, boolean enableLuhnCheck, boolean isBrandSupported) {
        return this.cardValidationMapper.a(cardNumber, we.h.f84098a.a(cardNumber, enableLuhnCheck, isBrandSupported));
    }

    private final FieldState<String> g1(String expiryDate, Brand.d expiryDatePolicy) {
        return this.cardValidationMapper.b(expiryDate, we.h.f84098a.c(expiryDate, expiryDatePolicy));
    }

    private final FieldState<String> h1(String holderName) {
        return (getComponentParams().getIsHolderNameRequired() && x60.r.q0(holderName)) ? new FieldState<>(holderName, new t.Invalid(ne.m.f52588r, false, 2, null)) : new FieldState<>(holderName, t.b.f58004a);
    }

    private final FieldState<String> i1(String kcpBirthDateOrTaxNumber) {
        return L0() ? we.k.f84104a.a(kcpBirthDateOrTaxNumber) : new FieldState<>(kcpBirthDateOrTaxNumber, t.b.f58004a);
    }

    private final FieldState<String> j1(String kcpCardPassword) {
        return L0() ? we.k.f84104a.b(kcpCardPassword) : new FieldState<>(kcpCardPassword, t.b.f58004a);
    }

    private final FieldState<String> k1(String securityCode, DetectedCardType cardType) {
        return this.cardValidationMapper.c(securityCode, we.h.f84098a.e(securityCode, cardType, N0(cardType)));
    }

    private final FieldState<String> l1(String socialSecurityNumber) {
        return M0() ? rl.l.f66002a.c(socialSecurityNumber) : new FieldState<>(socialSecurityNumber, t.b.f58004a);
    }

    private final CardComponentState o0(CardOutputData outputData) {
        CardBrand cardBrand;
        z30.l<? super String, j0> lVar;
        CardComponentState value;
        String strB = outputData.d().b();
        DualBrandData dualBrandData = outputData.getDualBrandData();
        if (dualBrandData == null || (cardBrand = dualBrandData.getSelectedBrand()) == null) {
            DetectedCardType detectedCardType = (DetectedCardType) kotlin.collections.u.u0(outputData.f());
            if (detectedCardType != null) {
                CardBrand cardBrand2 = detectedCardType.getCardBrand();
                cardBrand = cardBrand2;
            } else {
                cardBrand = null;
            }
        } else {
            cardBrand = cardBrand2;
        }
        String strR1 = (!outputData.d().getValidation().a() || strB.length() < 16) ? x60.r.r1(strB, 6) : x60.r.r1(strB, 8);
        b0<CardComponentState> b0Var = this._componentStateFlow;
        if (!s.e((b0Var == null || (value = b0Var.getValue()) == null) ? null : value.getBinValue(), strR1) && (lVar = this.onBinValueListener) != null) {
            lVar.invoke(strR1);
        }
        String str = this.publicKey;
        if (!outputData.x() || str == null) {
            return new CardComponentState(new PaymentComponentData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16376, null), outputData.x(), str != null, cardBrand, strR1, null);
        }
        b.a aVar = new b.a();
        try {
            aVar.e(outputData.d().b());
            if (!I0(this, null, 1, null)) {
                String strB2 = outputData.q().b();
                if (strB2.length() > 0) {
                    aVar.c(strB2);
                }
            }
            String strB3 = outputData.h().b();
            if (!x60.r.q0(strB3)) {
                ExpiryDate expiryDateB = ExpiryDate.INSTANCE.b(strB3);
                aVar.d(String.valueOf(expiryDateB.getExpiryMonth()), String.valueOf(expiryDateB.getExpiryYear()));
            }
            return R0(this.cardEncryptor.a(aVar.a(), str), outputData, strB, cardBrand, strR1);
        } catch (EncryptionException e11) {
            ff.j jVar = ff.j.f30326a;
            String type = this.paymentMethod.getType();
            if (type == null) {
                type = "";
            }
            this.analyticsManager.b(ff.j.f(jVar, type, ff.i.ENCRYPTION, null, null, 12, null));
            this.exceptionChannel.a(e11);
            return new CardComponentState(new PaymentComponentData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16376, null), false, true, cardBrand, strR1, null);
        }
    }

    static /* synthetic */ CardComponentState p0(f fVar, CardOutputData cardOutputData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cardOutputData = fVar.b();
        }
        return fVar.o0(cardOutputData);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final ue.CardOutputData q0(java.util.List<com.adyen.checkout.card.internal.data.model.DetectedCardType> r35, java.util.List<pl.AddressListItem> r36, java.util.List<pl.AddressListItem> r37) {
        /*
            Method dump skipped, instruction units count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: te.f.q0(java.util.List, java.util.List, java.util.List):ue.h");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ CardOutputData r0(f fVar, List list, List list2, List list3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = kotlin.collections.u.n();
        }
        if ((i11 & 2) != 0) {
            list2 = kotlin.collections.u.n();
        }
        if ((i11 & 4) != 0) {
            list3 = kotlin.collections.u.n();
        }
        return fVar.q0(list, list2, list3);
    }

    private final void s0() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = f.class.getName();
            s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "fetchPublicKey", null);
        }
        f70.k.d(x0(), null, null, new d(null), 3, null);
    }

    private final String t0(List<DetectedCardType> detectedCardTypes, DualBrandData dualBrandData) {
        Object next;
        CardBrand cardBrand;
        if (dualBrandData != null) {
            CardBrand selectedBrand = dualBrandData.getSelectedBrand();
            if (selectedBrand != null) {
                return selectedBrand.getTxVariant();
            }
            return null;
        }
        Iterator<T> it = detectedCardTypes.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((DetectedCardType) next).getIsReliable()) {
                break;
            }
        }
        DetectedCardType detectedCardType = (DetectedCardType) next;
        DetectedCardType detectedCardType2 = (DetectedCardType) kotlin.collections.u.u0(detectedCardTypes);
        if (detectedCardType == null) {
            detectedCardType = detectedCardType2;
        }
        if (detectedCardType == null || (cardBrand = detectedCardType.getCardBrand()) == null) {
            return null;
        }
        return cardBrand.getTxVariant();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<ue.CardListItem> u0(java.util.List<com.adyen.checkout.card.internal.data.model.DetectedCardType> r9) {
        /*
            r8 = this;
            boolean r0 = r9.isEmpty()
            ue.d r1 = r8.getComponentParams()
            java.util.List r1 = r1.n()
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r4 = kotlin.collections.u.y(r1, r3)
            r2.<init>(r4)
            java.util.Iterator r1 = r1.iterator()
        L1b:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L65
            java.lang.Object r4 = r1.next()
            sf.c r4 = (sf.CardBrand) r4
            if (r0 != 0) goto L53
            java.util.ArrayList r5 = new java.util.ArrayList
            int r6 = kotlin.collections.u.y(r9, r3)
            r5.<init>(r6)
            java.util.Iterator r6 = r9.iterator()
        L36:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L4a
            java.lang.Object r7 = r6.next()
            com.adyen.checkout.card.internal.data.model.a r7 = (com.adyen.checkout.card.internal.data.model.DetectedCardType) r7
            sf.c r7 = r7.getCardBrand()
            r5.add(r7)
            goto L36
        L4a:
            boolean r5 = r5.contains(r4)
            if (r5 == 0) goto L51
            goto L53
        L51:
            r5 = 0
            goto L54
        L53:
            r5 = 1
        L54:
            ue.d r6 = r8.getComponentParams()
            com.adyen.checkout.core.Environment r6 = r6.getEnvironment()
            ue.g r7 = new ue.g
            r7.<init>(r4, r5, r6)
            r2.add(r7)
            goto L1b
        L65:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: te.f.u0(java.util.List):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final o0 x0() {
        o0 o0Var = this._coroutineScope;
        if (o0Var != null) {
            return o0Var;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final String y0() {
        return this.paymentMethod.getFundingSource();
    }

    private final ue.j z0() {
        return J0() ? ue.j.REQUIRED : ue.j.HIDDEN;
    }

    @Override // ol.c
    public void A(String query) {
        s.i(query, "query");
        this.addressLookupDelegate.A(query);
    }

    @Override // ol.c
    /* JADX INFO: renamed from: B */
    public ol.a getAddressDelegate() {
        return this.addressLookupDelegate.getAddressDelegate();
    }

    public i70.g<CardComponentState> C0() {
        return this.submitFlow;
    }

    @Override // ol.c
    public i70.g<String> E() {
        return this.addressLookupDelegate.E();
    }

    @Override // te.c
    public void F() {
        this.addressLookupDelegate.L(x0(), this.inputData.getAddress());
        this._viewFlow.a(a.C1097a.f73565b);
    }

    @Override // te.c
    public void G(int resultCode, String pan, Integer expiryMonth, Integer expiryYear) {
        a.Log logB = resultCode == 0 ? pe.a.f61402a.b(X()) : (pan == null && expiryMonth == null && expiryYear == null) ? pe.a.f61402a.c(X()) : resultCode == -1 ? pe.a.f61402a.e(X()) : null;
        if (logB != null) {
            this.analyticsManager.b(logB);
        }
        a(new h(pan, expiryMonth, expiryYear));
    }

    @Override // ol.c
    public i70.g<AddressInputModel> H() {
        return this.addressLookupDelegate.H();
    }

    @Override // ol.a
    public AddressOutputData J() {
        return b().getAddressState();
    }

    @Override // ol.c
    public void L(o0 coroutineScope, AddressInputModel addressInputModel) {
        s.i(coroutineScope, "coroutineScope");
        s.i(addressInputModel, "addressInputModel");
        this.addressLookupDelegate.L(coroutineScope, addressInputModel);
    }

    @Override // te.c
    public void M(z30.l<? super String, j0> listener) {
        this.onBinValueListener = listener;
    }

    @Override // ol.c
    public void S() {
        this.addressLookupDelegate.S();
    }

    @Override // ol.g
    public boolean T() {
        return o() && getComponentParams().getIsSubmitButtonVisible();
    }

    public void T0() {
        this.observerRepository.b();
    }

    @Override // te.c
    public void V(boolean didDisplay) {
        this.analyticsManager.b(didDisplay ? pe.a.f61402a.d(X()) : pe.a.f61402a.c(X()));
    }

    @Override // ol.c
    public i70.g<pl.e> W() {
        return this.addressLookupDelegate.W();
    }

    @Override // nf.e
    public String X() {
        String type = this.paymentMethod.getType();
        return type == null ? "unknown" : type;
    }

    @Override // ol.c
    public void Y() {
        this.addressLookupDelegate.Y();
    }

    @Override // te.c
    public void a(z30.l<? super CardInputData, j0> update) {
        s.i(update, "update");
        update.invoke(this.inputData);
        S0();
    }

    @Override // te.c
    public void a0(z30.l<? super List<BinLookupData>, j0> listener) {
        this.onBinLookupListener = listener;
    }

    @Override // te.c
    public CardOutputData b() {
        return this._outputDataFlow.getValue();
    }

    @Override // ol.a
    public i70.g<AddressOutputData> b0() {
        return (i70.g) this.addressOutputDataFlow.getValue();
    }

    public final void b1(CardOutputData outputData) {
        s.i(outputData, "outputData");
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = f.class.getName();
            s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "updateComponentState", null);
        }
        this._componentStateFlow.a(o0(outputData));
    }

    @Override // te.c
    public i70.g<CardOutputData> c() {
        return this.outputDataFlow;
    }

    @Override // te.c
    public void c0(boolean isAvailable) {
        this.analyticsManager.b(isAvailable ? pe.a.f61402a.a(X()) : pe.a.f61402a.f(X()));
    }

    @Override // ol.c
    public void clear() {
        this.addressLookupDelegate.clear();
    }

    @Override // nf.b
    public void f() {
        T0();
        this._coroutineScope = null;
        this.onBinValueListener = null;
        this.onBinLookupListener = null;
        this.addressLookupDelegate.clear();
        this.analyticsManager.c(this);
    }

    @Override // ol.c
    public boolean h(LookupAddress lookupAddress) {
        s.i(lookupAddress, "lookupAddress");
        return this.addressLookupDelegate.h(lookupAddress);
    }

    @Override // ol.d0
    public i70.g<ol.j> k() {
        return this.viewFlow;
    }

    @Override // ol.g
    public void l() {
        this.submitHandler.i(this._componentStateFlow.getValue());
    }

    @Override // te.c, ol.c
    public void n(df.e addressLookupCallback) {
        s.i(addressLookupCallback, "addressLookupCallback");
        this.addressLookupDelegate.n(addressLookupCallback);
    }

    @Override // ol.g
    public boolean o() {
        return this._viewFlow.getValue() instanceof ol.f;
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        this._coroutineScope = coroutineScope;
        this.submitHandler.g(coroutineScope, w0());
        E0(coroutineScope);
        s0();
        Y0();
        Z0();
        if ((getComponentParams().getAddressParams() instanceof g.FullAddress) || (getComponentParams().getAddressParams() instanceof g.b)) {
            a1();
            X0();
            U0();
        }
        i70.i.K(i70.i.P(this.addressLookupDelegate.H(), new g(null)), coroutineScope);
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, z30.l<? super ef.s<CardComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(w0(), w(), C0(), lifecycleOwner, coroutineScope, callback);
    }

    @Override // te.c
    public boolean t() {
        if (!s.e(this._viewFlow.getValue(), a.C1097a.f73565b)) {
            return false;
        }
        getAddressDelegate().y(C1101f.f73612b);
        this._viewFlow.a(a.b.f73566b);
        return true;
    }

    @Override // te.c, ol.c
    public void u(df.f addressLookupResult) {
        s.i(addressLookupResult, "addressLookupResult");
        this.addressLookupDelegate.u(addressLookupResult);
    }

    @Override // te.c, ol.c
    public void v(List<LookupAddress> options) {
        s.i(options, "options");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = f.class.getName();
            s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "update address lookup options " + options, null);
        }
        this.addressLookupDelegate.v(options);
    }

    @Override // nf.b
    /* JADX INFO: renamed from: v0, reason: from getter */
    public CardComponentParams getComponentParams() {
        return this.componentParams;
    }

    public i70.g<CheckoutException> w() {
        return this.exceptionFlow;
    }

    public i70.g<CardComponentState> w0() {
        return this.componentStateFlow;
    }

    @Override // ol.b0
    public i70.g<u> x() {
        return this.uiEventFlow;
    }

    @Override // ol.a
    public void y(z30.l<? super AddressInputModel, j0> update) {
        s.i(update, "update");
        a(new r(update));
    }

    @Override // ol.b0
    public i70.g<v> z() {
        return this.uiStateFlow;
    }
}
