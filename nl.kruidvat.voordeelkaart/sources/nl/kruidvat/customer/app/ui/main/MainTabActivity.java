package nl.kruidvat.customer.app.ui.main;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.webkit.WebView;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.fragment.NavHostFragment;
import androidx.view.C1418y;
import androidx.view.ComponentActivity;
import androidx.view.Lifecycle;
import androidx.view.ViewModelStore;
import androidx.view.q0;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.viewmodel.CreationExtras;
import b80.a;
import com.adjust.sdk.Constants;
import com.adyen.checkout.components.core.internal.data.model.StatusResponse;
import com.adyen.threeds2.R;
import com.google.firebase.perf.metrics.Trace;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.ovolab.asw.consumer2.UserRepository;
import com.ovolab.asw.consumer2.UserState;
import com.ovolab.asw.consumer2.app.ConsumerAppEvents;
import com.ovolab.asw.consumer2.app.versioning.VersionChecker;
import com.ovolab.asw.consumer2.app.versioning.VersionCheckerExtKt;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent;
import com.ovolab.waiting_room.manager.WaitingRoomManagerState;
import da0.j;
import f70.e1;
import f70.k2;
import f70.o0;
import f70.p0;
import f70.w2;
import fc0.h0;
import g9.s0;
import i70.b0;
import id0.ProductListParams;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC1837i2;
import kotlin.AbstractC2194c0;
import kotlin.AbstractC2200e0;
import kotlin.C1424e;
import kotlin.C1426g;
import kotlin.C1434o;
import kotlin.C1815d0;
import kotlin.C1851m0;
import kotlin.C1864p1;
import kotlin.C1876s1;
import kotlin.C1886v1;
import kotlin.C3480r9;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC2211i;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.g9;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l30.v;
import l30.z;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.core.KVUtils;
import nl.kruidvat.customer.app.ui.credentials.registration.RegistrationFragment;
import nl.kruidvat.customer.app.ui.digital_saving.DigitalSavingsFragment;
import nl.kruidvat.customer.app.ui.engagement.EngagementWebFragment;
import nl.kruidvat.customer.app.ui.enrollment.BecomeMemberFragment;
import nl.kruidvat.customer.app.ui.enrollment.PromoteClubFragment;
import nl.kruidvat.customer.app.ui.gandalf.GandalfPageFragment;
import nl.kruidvat.customer.app.ui.main.LoginState;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.app.ui.main.c;
import nl.kruidvat.customer.app.ui.plp.ProductListFragment;
import nl.kruidvat.customer.app.ui.web.WebFragment;
import nl.kruidvat.customer.model.PLPType;
import nl.kruidvat.customer.service.KruidvatFirebaseMessagingService;
import pc0.IntentState;
import pc0.z0;
import qc0.MaintenanceUiState;
import t2.o4;
import t2.s4;
import t2.z4;
import v4.r1;
import xd0.w;
import xd0.x;

/* JADX INFO: compiled from: MainTabActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¤\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0002°\u0001\b\u0007\u0018\u0000 Á\u00012\u00020\u00012\u00020\u0002:\u0001nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J#\u0010\u0012\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u0019J\u001f\u0010\"\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010\u0004J\u0019\u0010'\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010%H\u0015¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0014¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0007H\u0015¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0007H\u0014¢\u0006\u0004\b+\u0010\u0004J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b,\u0010\u0019J\u0015\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\r¢\u0006\u0004\b.\u0010/J\u0019\u00101\u001a\u00020\u00072\n\b\u0002\u00100\u001a\u0004\u0018\u00010%¢\u0006\u0004\b1\u0010(J\r\u00102\u001a\u00020\u0007¢\u0006\u0004\b2\u0010\u0004J\r\u00103\u001a\u00020\u0007¢\u0006\u0004\b3\u0010\u0004J\u0019\u00106\u001a\u00020\u00072\n\b\u0002\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u0007¢\u0006\u0004\b8\u0010\u0004J\u0019\u00109\u001a\u00020\u00072\n\b\u0002\u00100\u001a\u0004\u0018\u00010%¢\u0006\u0004\b9\u0010(J\u0019\u0010;\u001a\u00020\u00072\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b;\u0010\u0017J\r\u0010<\u001a\u00020\u0007¢\u0006\u0004\b<\u0010\u0004J\u0015\u0010>\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u0014¢\u0006\u0004\b>\u0010\u0017J\u0015\u0010A\u001a\u00020\u00072\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ+\u0010F\u001a\u00020\u00072\b\u0010C\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010D\u001a\u00020\r2\b\b\u0002\u0010E\u001a\u00020\r¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\u00072\b\u0010I\u001a\u0004\u0018\u00010H¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020\u00072\b\u0010L\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\bM\u0010\u0017J-\u0010Q\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u00142\u0016\b\u0002\u0010P\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0007\u0018\u00010O¢\u0006\u0004\bQ\u0010RJ\r\u0010S\u001a\u00020\u0007¢\u0006\u0004\bS\u0010\u0004J\u0017\u0010V\u001a\u00020\u00072\b\u0010U\u001a\u0004\u0018\u00010T¢\u0006\u0004\bV\u0010WJ\u001f\u0010[\u001a\u00020\u00072\u0006\u0010Y\u001a\u00020X2\b\u0010Z\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b[\u0010\\J\u001f\u0010]\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u00142\b\u0010Z\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b]\u0010^J9\u0010c\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u00142\n\b\u0002\u0010_\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010a\u001a\u0004\u0018\u00010`2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010`¢\u0006\u0004\bc\u0010dJ!\u0010g\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u00142\n\b\u0003\u0010f\u001a\u0004\u0018\u00010e¢\u0006\u0004\bg\u0010hJ\u0019\u0010i\u001a\u00020\u00072\n\b\u0002\u0010I\u001a\u0004\u0018\u00010H¢\u0006\u0004\bi\u0010KJ\r\u0010j\u001a\u00020\u0007¢\u0006\u0004\bj\u0010\u0004J\r\u0010k\u001a\u00020\u0007¢\u0006\u0004\bk\u0010\u0004J\u0019\u0010n\u001a\u00020\u00072\b\u0010m\u001a\u0004\u0018\u00010lH\u0016¢\u0006\u0004\bn\u0010oJ)\u0010s\u001a\u00020\u00072\u0006\u0010p\u001a\u00020e2\u0006\u0010q\u001a\u00020e2\b\u0010r\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\bs\u0010tR\u0016\u0010x\u001a\u00020u8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010wR\u001b\u0010~\u001a\u00020y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R\u001f\u0010\u0083\u0001\u001a\u00020\u007f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0080\u0001\u0010{\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R \u0010\u0088\u0001\u001a\u00030\u0084\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0085\u0001\u0010{\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R \u0010\u008d\u0001\u001a\u00030\u0089\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008a\u0001\u0010{\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R \u0010\u0092\u0001\u001a\u00030\u008e\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008f\u0001\u0010{\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R \u0010\u0097\u0001\u001a\u00030\u0093\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0094\u0001\u0010{\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R \u0010\u009c\u0001\u001a\u00030\u0098\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0099\u0001\u0010{\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0019\u0010\u009f\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0019\u0010¡\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010\u009e\u0001R \u0010¦\u0001\u001a\u00030¢\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b£\u0001\u0010{\u001a\u0006\b¤\u0001\u0010¥\u0001R \u0010«\u0001\u001a\u00030§\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¨\u0001\u0010{\u001a\u0006\b©\u0001\u0010ª\u0001R!\u0010¯\u0001\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¬\u0001\u0010{\u001a\u0006\b\u00ad\u0001\u0010®\u0001R\u0018\u0010³\u0001\u001a\u00030°\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R \u0010¸\u0001\u001a\u00030´\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bµ\u0001\u0010{\u001a\u0006\b¶\u0001\u0010·\u0001R\u001a\u0010¼\u0001\u001a\u00030¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001e\u0010À\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001¨\u0006Ë\u0001²\u0006\u000e\u0010Ã\u0001\u001a\u00030Â\u00018\nX\u008a\u0084\u0002²\u0006\u000e\u0010Å\u0001\u001a\u00030Ä\u00018\nX\u008a\u0084\u0002²\u0006\u000e\u0010Ç\u0001\u001a\u00030Æ\u00018\nX\u008a\u0084\u0002²\u0006\u000e\u0010É\u0001\u001a\u00030È\u00018\nX\u008a\u0084\u0002²\u0006\r\u0010Ê\u0001\u001a\u00020\u001f8\nX\u008a\u0084\u0002"}, d2 = {"Lnl/kruidvat/customer/app/ui/main/MainTabActivity;", "Lpa0/a;", "Leg/m;", "<init>", "()V", "Le9/m0;", "navHostController", "Ll30/j0;", "H0", "(Le9/m0;)V", "n1", "Landroid/content/Intent;", "intent", "", "G0", "(Landroid/content/Intent;)Z", "n0", "skipDeepLink", "G1", "(Landroid/content/Intent;Z)V", "", Constants.DEEPLINK, "b1", "(Ljava/lang/String;)V", "I0", "(Landroid/content/Intent;)V", "Lnl/kruidvat/customer/app/ui/main/a;", "loginState", "z0", "(Lnl/kruidvat/customer/app/ui/main/a;)V", "B0", "Lxd0/x$c;", "nav", "Le9/s1;", "C0", "(Lxd0/x$c;Le9/s1;)V", "K1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "onResume", "onStop", "onNewIntent", "resetStack", "l1", "(Z)V", "args", "h1", "B1", "m1", "Lra0/c;", "customAction", "x1", "(Lra0/c;)V", "q1", "c1", "selectedTab", "z1", "C1", "searchTerm", "D1", "Lid0/r0;", "params", "w1", "(Lid0/r0;)V", "productCode", "scrollToMedicalInfo", "scrollToGSESInfo", "u1", "(Ljava/lang/String;ZZ)V", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "t1", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;)V", "digitalSavingsUrl", "e1", "url", "Lkotlin/Function1;", "onNavigate", "j1", "(Ljava/lang/String;Lz30/l;)V", "I1", "Lda0/j;", "origin", "A1", "(Lda0/j;)V", "Landroid/net/Uri;", "uri", "cookieUrl", "r1", "(Landroid/net/Uri;Ljava/lang/String;)V", "s1", "(Ljava/lang/String;Ljava/lang/String;)V", OTUXParamsKeys.OT_UX_TITLE, "Lv4/r1;", "titleColor", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "E1", "(Ljava/lang/String;Ljava/lang/String;Lv4/r1;Lv4/r1;)V", "", "navigateTo", "f1", "(Ljava/lang/String;Ljava/lang/Integer;)V", "o1", "m0", "j0", "Leg/n;", "sessionDropInResult", "a", "(Leg/n;)V", "requestCode", StatusResponse.RESULT_CODE, "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lme0/a;", "f", "Lme0/a;", "binding", "Lpc0/z0;", "g", "Ll30/m;", "s0", "()Lpc0/z0;", "mainViewModel", "Lrb0/r;", "h", "r0", "()Lrb0/r;", "catalogViewModel", "Lwd0/j;", "i", "p0", "()Lwd0/j;", "barcodeScanViewModel", "Lnl/kruidvat/customer/app/ui/account/mycard/a;", "j", "u0", "()Lnl/kruidvat/customer/app/ui/account/mycard/a;", "myCardViewModel", "Lfc0/h0;", "k", "q0", "()Lfc0/h0;", "becomeMemberViewModel", "Lxd0/x;", "l", "w0", "()Lxd0/x;", "splashViewModel", "Lqc0/r;", "m", "t0", "()Lqc0/r;", "maintenanceViewModel", "n", "Z", "isBackgroundedWithWaitingRoom", "o", "shouldShowWR", "Lnl/kruidvat/customer/app/core/c;", "p", "y0", "()Lnl/kruidvat/customer/app/core/c;", "urlManager", "Lfd0/c;", "q", "o0", "()Lfd0/c;", "adyenManager", "r", "v0", "()Le9/m0;", "navController", "nl/kruidvat/customer/app/ui/main/MainTabActivity$b", "x", "Lnl/kruidvat/customer/app/ui/main/MainTabActivity$b;", "events", "Le9/v1$a;", "y", "x0", "()Le9/v1$a;", "tabNavOptions", "Ljava/util/concurrent/atomic/AtomicBoolean;", "A", "Ljava/util/concurrent/atomic/AtomicBoolean;", "notificationsAsked", "Landroidx/activity/result/ActivityResultLauncher;", "B", "Landroidx/activity/result/ActivityResultLauncher;", "notificationsPermissionLauncher", "C", "Lxd0/x$d;", "state", "Lcom/ovolab/asw/consumer2/UserState;", "userState", "Lqc0/q;", "maintenanceState", "Lcom/ovolab/waiting_room/manager/WaitingRoomManagerState;", "waitingRoomState", "navigation", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class MainTabActivity extends pa0.a implements eg.m {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int D = 8;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private AtomicBoolean notificationsAsked;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final ActivityResultLauncher<String> notificationsPermissionLauncher;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private me0.a binding;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final l30.m mainViewModel;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final l30.m catalogViewModel;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final l30.m barcodeScanViewModel;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final l30.m myCardViewModel;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final l30.m becomeMemberViewModel;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final l30.m splashViewModel;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final l30.m maintenanceViewModel;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean isBackgroundedWithWaitingRoom;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean shouldShowWR;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final l30.m urlManager;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final l30.m adyenManager;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final l30.m navController;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final b events;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final l30.m tabNavOptions;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.main.MainTabActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MainTabActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lnl/kruidvat/customer/app/ui/main/MainTabActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", Constants.DEEPLINK, "messageId", "deliveryId", "notificationEventName", "notificationEventClickText", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "TAG", "Ljava/lang/String;", "DEEP_LINK", "NOTIFICATION_EVENT_NAME", "NOTIFICATION_EVENT_CLICK_TEXT", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                str = null;
            }
            if ((i11 & 4) != 0) {
                str2 = null;
            }
            if ((i11 & 8) != 0) {
                str3 = null;
            }
            if ((i11 & 16) != 0) {
                str4 = null;
            }
            if ((i11 & 32) != 0) {
                str5 = null;
            }
            return companion.a(context, str, str2, str3, str4, str5);
        }

        public final Intent a(Context context, String deeplink, String messageId, String deliveryId, String notificationEventName, String notificationEventClickText) {
            kotlin.jvm.internal.s.i(context, "context");
            Intent intent = new Intent(context, (Class<?>) MainTabActivity.class);
            if (deeplink != null) {
                intent.putExtra("DEEP_LINK", deeplink);
            }
            if (messageId != null) {
                intent.putExtra("notification_message_id", messageId);
            }
            if (deliveryId != null) {
                intent.putExtra("notification_delivery_id", deliveryId);
            }
            if (notificationEventName != null) {
                intent.putExtra("notification_event_namr", notificationEventName);
            }
            if (notificationEventClickText != null) {
                intent.putExtra("notification_event_click_text", notificationEventClickText);
            }
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MainTabActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"nl/kruidvat/customer/app/ui/main/MainTabActivity$b", "Lcom/ovolab/asw/consumer2/app/ConsumerAppEvents;", "Ll30/j0;", "onServiceInitCompleted", "()V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends ConsumerAppEvents {
        b() {
        }

        @Override // com.ovolab.asw.consumer2.app.ConsumerAppEvents
        public void onServiceInitCompleted() {
            KVUtils kVUtils = KVUtils.f52869a;
            Context applicationContext = MainTabActivity.this.getApplicationContext();
            kotlin.jvm.internal.s.h(applicationContext, "getApplicationContext(...)");
            ja0.a aVarF = kVUtils.f(applicationContext);
            if (aVarF == null || !aVarF.getEnabled()) {
                MainTabActivity.this.K1();
                return;
            }
            x xVarW0 = MainTabActivity.this.w0();
            Context applicationContext2 = MainTabActivity.this.getApplicationContext();
            kotlin.jvm.internal.s.h(applicationContext2, "getApplicationContext(...)");
            xVarW0.I(kVUtils.g(applicationContext2), p0.a(w2.b(null, 1, null).plus(e1.c())));
            MainTabActivity.this.w0().S();
        }
    }

    /* JADX INFO: compiled from: MainTabActivity.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$handleNotification$1", f = "MainTabActivity.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f54323b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f54324c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, String str2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f54323b = str;
            this.f54324c = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f54323b, this.f54324c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f54322a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            try {
                qy.b.c().k(x60.r.v(this.f54323b), this.f54324c);
                lk0.a.INSTANCE.h("KVFBMessagingService").a("notifyOpening -> onComplete", new Object[0]);
            } catch (Exception e11) {
                e11.printStackTrace();
                lk0.a.INSTANCE.h("KVFBMessagingService").a("notifyOpening -> %s", l30.g.c(e11));
                ou.h.a(com.google.firebase.c.f18974a).d("Error handleIntent Neolane " + e11.getMessage());
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MainTabActivity.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$initMainApp$1", f = "MainTabActivity.kt", l = {302}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54325a;

        /* JADX INFO: compiled from: MainTabActivity.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$initMainApp$1$1", f = "MainTabActivity.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/UserState$Result;", "it", "Ll30/j0;", "<anonymous>", "(Lcom/ovolab/asw/consumer2/UserState$Result;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<UserState.Result, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54326a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f54327b;

            a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(UserState.Result result, Continuation<? super j0> continuation) {
                return ((a) create(result, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation);
                aVar.f54327b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                UserState.Result result = (UserState.Result) this.f54327b;
                q30.b.f();
                if (this.f54326a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                e90.a.f25306a.c(result.getUser());
                return j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class b implements i70.g<Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.g f54328a;

            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ i70.h f54329a;

                /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.main.MainTabActivity$d$b$a$a, reason: collision with other inner class name */
                @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$initMainApp$1$invokeSuspend$$inlined$filterIsInstance$1$2", f = "MainTabActivity.kt", l = {50}, m = "emit", v = 1)
                @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                public static final class C0850a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f54330a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f54331b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    Object f54332c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    Object f54333d;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    Object f54335f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    Object f54336g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    int f54337h;

                    public C0850a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f54330a = obj;
                        this.f54331b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(i70.h hVar) {
                    this.f54329a = hVar;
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
                        boolean r0 = r6 instanceof nl.kruidvat.customer.app.ui.main.MainTabActivity.d.b.a.C0850a
                        if (r0 == 0) goto L13
                        r0 = r6
                        nl.kruidvat.customer.app.ui.main.MainTabActivity$d$b$a$a r0 = (nl.kruidvat.customer.app.ui.main.MainTabActivity.d.b.a.C0850a) r0
                        int r1 = r0.f54331b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f54331b = r1
                        goto L18
                    L13:
                        nl.kruidvat.customer.app.ui.main.MainTabActivity$d$b$a$a r0 = new nl.kruidvat.customer.app.ui.main.MainTabActivity$d$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f54330a
                        java.lang.Object r1 = q30.b.f()
                        int r2 = r0.f54331b
                        r3 = 1
                        if (r2 == 0) goto L39
                        if (r2 != r3) goto L31
                        java.lang.Object r5 = r0.f54336g
                        i70.h r5 = (i70.h) r5
                        java.lang.Object r5 = r0.f54333d
                        nl.kruidvat.customer.app.ui.main.MainTabActivity$d$b$a$a r5 = (nl.kruidvat.customer.app.ui.main.MainTabActivity.d.b.a.C0850a) r5
                        l30.v.b(r6)
                        goto L66
                    L31:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L39:
                        l30.v.b(r6)
                        i70.h r6 = r4.f54329a
                        boolean r2 = r5 instanceof com.ovolab.asw.consumer2.UserState.Result
                        if (r2 == 0) goto L66
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r5)
                        r0.f54332c = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r0)
                        r0.f54333d = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r5)
                        r0.f54335f = r2
                        java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
                        r0.f54336g = r2
                        r2 = 0
                        r0.f54337h = r2
                        r0.f54331b = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L66
                        return r1
                    L66:
                        l30.j0 r5 = l30.j0.f45804a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.main.MainTabActivity.d.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(i70.g gVar) {
                this.f54328a = gVar;
            }

            @Override // i70.g
            public Object collect(i70.h<? super Object> hVar, Continuation continuation) {
                Object objCollect = this.f54328a.collect(new a(hVar), continuation);
                return objCollect == q30.b.f() ? objCollect : j0.f45804a;
            }
        }

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new d(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54325a;
            if (i11 == 0) {
                v.b(obj);
                b bVar = new b(UserRepository.INSTANCE.getUserState());
                a aVar = new a(null);
                this.f54325a = 1;
                if (i70.i.j(bVar, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: MainTabActivity.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$initMainApp$2", f = "MainTabActivity.kt", l = {308}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54338a;

        /* JADX INFO: compiled from: MainTabActivity.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$initMainApp$2$1", f = "MainTabActivity.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "inMaintenance", "Ll30/j0;", "<anonymous>", "(Z)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<Boolean, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54340a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ boolean f54341b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ MainTabActivity f54342c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(MainTabActivity mainTabActivity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f54342c = mainTabActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f54342c, continuation);
                aVar.f54341b = ((Boolean) obj).booleanValue();
                return aVar;
            }

            @Override // z30.p
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super j0> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                boolean z11 = this.f54341b;
                q30.b.f();
                if (this.f54340a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                if (z11) {
                    this.f54342c.n1();
                }
                return j0.f45804a;
            }

            public final Object invoke(boolean z11, Continuation<? super j0> continuation) {
                return ((a) create(Boolean.valueOf(z11), continuation)).invokeSuspend(j0.f45804a);
            }
        }

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return MainTabActivity.this.new e(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54338a;
            if (i11 == 0) {
                v.b(obj);
                i70.g<Boolean> gVarO = KVApp.INSTANCE.get().O();
                a aVar = new a(MainTabActivity.this, null);
                this.f54338a = 1;
                if (i70.i.j(gVarO, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: MainTabActivity.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$initMainApp$4", f = "MainTabActivity.kt", l = {324}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54343a;

        /* JADX INFO: compiled from: MainTabActivity.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$initMainApp$4$2", f = "MainTabActivity.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lpc0/a;", "state", "Ll30/j0;", "<anonymous>", "(Lpc0/a;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<IntentState, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54345a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f54346b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ MainTabActivity f54347c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(MainTabActivity mainTabActivity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f54347c = mainTabActivity;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(IntentState intentState, Continuation<? super j0> continuation) {
                return ((a) create(intentState, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f54347c, continuation);
                aVar.f54346b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                IntentState intentState = (IntentState) this.f54346b;
                q30.b.f();
                if (this.f54345a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                Intent intentC = intentState.c();
                if (intentC != null) {
                    MainTabActivity.H1(this.f54347c, intentC, false, 2, null);
                }
                return j0.f45804a;
            }
        }

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean l(IntentState intentState, IntentState intentState2) {
            Intent intentC = intentState.c();
            String dataString = intentC != null ? intentC.getDataString() : null;
            Intent intentC2 = intentState2.c();
            return kotlin.jvm.internal.s.e(dataString, intentC2 != null ? intentC2.getDataString() : null);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return MainTabActivity.this.new f(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54343a;
            if (i11 == 0) {
                v.b(obj);
                i70.g gVarR = i70.i.r(MainTabActivity.this.s0().N(), new z30.p() { // from class: nl.kruidvat.customer.app.ui.main.d
                    @Override // z30.p
                    public final Object invoke(Object obj2, Object obj3) {
                        return Boolean.valueOf(MainTabActivity.f.l((IntentState) obj2, (IntentState) obj3));
                    }
                });
                a aVar = new a(MainTabActivity.this, null);
                this.f54343a = 1;
                if (i70.i.j(gVarR, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: MainTabActivity.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$onCreate$1", f = "MainTabActivity.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll30/j0;", "it", "<anonymous>", "(V)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements z30.p<j0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54348a;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j0 j0Var, Continuation<? super j0> continuation) {
            return ((g) create(j0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new g(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f54348a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            Process.killProcess(Process.myPid());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MainTabActivity.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$onCreate$2", f = "MainTabActivity.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54349a;

        /* JADX INFO: compiled from: MainTabActivity.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$onCreate$2$1", f = "MainTabActivity.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54351a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MainTabActivity f54352b;

            /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.main.MainTabActivity$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MainTabActivity.kt */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$onCreate$2$1$1", f = "MainTabActivity.kt", l = {}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lnl/kruidvat/customer/app/ui/main/a;", "loginState", "Ll30/j0;", "<anonymous>", "(Lnl/kruidvat/customer/app/ui/main/a;)V"}, k = 3, mv = {2, 2, 0})
            static final class C0851a extends kotlin.coroutines.jvm.internal.m implements z30.p<LoginState, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f54353a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                /* synthetic */ Object f54354b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ MainTabActivity f54355c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0851a(MainTabActivity mainTabActivity, Continuation<? super C0851a> continuation) {
                    super(2, continuation);
                    this.f54355c = mainTabActivity;
                }

                @Override // z30.p
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final Object invoke(LoginState loginState, Continuation<? super j0> continuation) {
                    return ((C0851a) create(loginState, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    C0851a c0851a = new C0851a(this.f54355c, continuation);
                    c0851a.f54354b = obj;
                    return c0851a;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    LoginState loginState = (LoginState) this.f54354b;
                    q30.b.f();
                    if (this.f54353a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                    if (this.f54355c.s0().S().getValue().getIsMainAppInitialized()) {
                        this.f54355c.z0(loginState);
                    }
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(MainTabActivity mainTabActivity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f54352b = mainTabActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f54352b, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f54351a;
                if (i11 == 0) {
                    v.b(obj);
                    i70.p0<LoginState> p0VarO = this.f54352b.s0().O();
                    C0851a c0851a = new C0851a(this.f54352b, null);
                    this.f54351a = 1;
                    if (i70.i.j(p0VarO, c0851a, this) == objF) {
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

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return MainTabActivity.this.new h(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54349a;
            if (i11 == 0) {
                v.b(obj);
                MainTabActivity mainTabActivity = MainTabActivity.this;
                Lifecycle.State state = Lifecycle.State.STARTED;
                a aVar = new a(mainTabActivity, null);
                this.f54349a = 1;
                if (q0.b(mainTabActivity, state, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: MainTabActivity.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$onCreate$3$1$1$1$1$1", f = "MainTabActivity.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54356a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C1876s1 f54358c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<x.c> f54359d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(C1876s1 c1876s1, InterfaceC3928t5<? extends x.c> interfaceC3928t5, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f54358c = c1876s1;
            this.f54359d = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return MainTabActivity.this.new i(this.f54358c, this.f54359d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((i) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f54356a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            lk0.a.INSTANCE.a("Splash nav is -> " + MainTabActivity.U0(this.f54359d), new Object[0]);
            MainTabActivity.this.C0(MainTabActivity.U0(this.f54359d), this.f54358c);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MainTabActivity.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$openGandalfPage$1", f = "MainTabActivity.kt", l = {826, 846}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f54360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f54361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f54362c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f54363d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l<Boolean, j0> f54364e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ MainTabActivity f54365f;

        /* JADX INFO: compiled from: MainTabActivity.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$openGandalfPage$1$1$1", f = "MainTabActivity.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54366a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MainTabActivity f54367b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f54368c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ z30.l<Boolean, j0> f54369d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(MainTabActivity mainTabActivity, String str, z30.l<? super Boolean, j0> lVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f54367b = mainTabActivity;
                this.f54368c = str;
                this.f54369d = lVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f54367b, this.f54368c, this.f54369d, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f54366a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                C1851m0 c1851m0V0 = this.f54367b.v0();
                if (c1851m0V0 != null) {
                    C1434o.c(c1851m0V0, nl.kruidvat.voordeelkaart.R.id.gandalfPageFragment, GandalfPageFragment.INSTANCE.a(this.f54368c), null, false, 12, null);
                }
                z30.l<Boolean, j0> lVar = this.f54369d;
                if (lVar == null) {
                    return null;
                }
                lVar.invoke(kotlin.coroutines.jvm.internal.b.a(true));
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(String str, z30.l<? super Boolean, j0> lVar, MainTabActivity mainTabActivity, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f54363d = str;
            this.f54364e = lVar;
            this.f54365f = mainTabActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new j(this.f54363d, this.f54364e, this.f54365f, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((j) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:45:0x00dc, code lost:
        
            if (r11 == r0) goto L46;
         */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00e7  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 241
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.main.MainTabActivity.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MainTabActivity.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$openProductList$1$1", f = "MainTabActivity.kt", l = {763, 771}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f54370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f54371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f54372c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f54373d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f54374e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f54375f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ MainTabActivity f54376g;

        /* JADX INFO: compiled from: MainTabActivity.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$openProductList$1$1$2$2$1", f = "MainTabActivity.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54377a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MainTabActivity f54378b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ GandalfAccountPersonalOffersComponent f54379c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(MainTabActivity mainTabActivity, GandalfAccountPersonalOffersComponent gandalfAccountPersonalOffersComponent, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f54378b = mainTabActivity;
                this.f54379c = gandalfAccountPersonalOffersComponent;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f54378b, this.f54379c, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f54377a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                C1851m0 c1851m0V0 = this.f54378b.v0();
                if (c1851m0V0 != null) {
                    a.Companion companion = b80.a.INSTANCE;
                    GandalfAccountPersonalOffersComponent gandalfAccountPersonalOffersComponent = this.f54379c;
                    String gandalfCategoryOffersComponentId = gandalfAccountPersonalOffersComponent != null ? gandalfAccountPersonalOffersComponent.getGandalfCategoryOffersComponentId() : null;
                    if (gandalfCategoryOffersComponentId == null) {
                        gandalfCategoryOffersComponentId = "";
                    }
                    c1851m0V0.O(companion.e(gandalfCategoryOffersComponentId, true));
                }
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, MainTabActivity mainTabActivity, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f54375f = str;
            this.f54376g = mainTabActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new k(this.f54375f, this.f54376g, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((k) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a2, code lost:
        
            if (f70.i.g(r4, r6, r8) == r0) goto L30;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r8.f54374e
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L27
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r0 = r8.f54371b
                com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent r0 = (com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent) r0
                java.lang.Object r0 = r8.f54370a
                java.util.List r0 = (java.util.List) r0
                l30.v.b(r9)
                goto La5
            L1b:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L23:
                l30.v.b(r9)
                goto L3f
            L27:
                l30.v.b(r9)
                nl.kruidvat.customer.app.core.KVApp$a r9 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
                com.ovolab.asw.consumer2.network.network.ApiManager r9 = r9.getApis()
                com.ovolab.asw.consumer2.network.network.controller.GenericController r9 = r9.getGenericController()
                java.lang.String r1 = r8.f54375f
                r8.f54374e = r3
                java.lang.Object r9 = la0.b.a(r9, r1, r8)
                if (r9 != r0) goto L3f
                goto La4
            L3f:
                com.ovolab.aswgandalf.model.GandalfResponse r9 = (com.ovolab.aswgandalf.model.GandalfResponse) r9
                if (r9 == 0) goto La5
                r1 = 0
                java.util.List r9 = com.ovolab.aswgandalf.model.GandalfResponse.getComponents$default(r9, r1, r3, r1)
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                java.util.Iterator r9 = r9.iterator()
            L51:
                boolean r4 = r9.hasNext()
                if (r4 == 0) goto L63
                java.lang.Object r4 = r9.next()
                boolean r5 = r4 instanceof com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent
                if (r5 == 0) goto L51
                r3.add(r4)
                goto L51
            L63:
                nl.kruidvat.customer.app.ui.main.MainTabActivity r9 = r8.f54376g
                java.util.Iterator r4 = r3.iterator()
            L69:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto L7f
                java.lang.Object r5 = r4.next()
                r6 = r5
                com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent r6 = (com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent) r6
                com.ovolab.aswgandalf.model.GandalfLayout r6 = r6.layoutType()
                com.ovolab.aswgandalf.model.GandalfLayout r7 = com.ovolab.aswgandalf.model.GandalfLayout.CLUB_OFFERS
                if (r6 != r7) goto L69
                goto L80
            L7f:
                r5 = r1
            L80:
                com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent r5 = (com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent) r5
                f70.k2 r4 = f70.e1.c()
                nl.kruidvat.customer.app.ui.main.MainTabActivity$k$a r6 = new nl.kruidvat.customer.app.ui.main.MainTabActivity$k$a
                r6.<init>(r9, r5, r1)
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.l.a(r3)
                r8.f54370a = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.l.a(r5)
                r8.f54371b = r9
                r9 = 0
                r8.f54372c = r9
                r8.f54373d = r9
                r8.f54374e = r2
                java.lang.Object r9 = f70.i.g(r4, r6, r8)
                if (r9 != r0) goto La5
            La4:
                return r0
            La5:
                l30.j0 r9 = l30.j0.f45804a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.main.MainTabActivity.k.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MainTabActivity.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$openWebView$1", f = "MainTabActivity.kt", l = {894}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class l extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54380a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f54382c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f54383d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ r1 f54384e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ r1 f54385f;

        /* JADX INFO: compiled from: MainTabActivity.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.main.MainTabActivity$openWebView$1$1", f = "MainTabActivity.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54386a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MainTabActivity f54387b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f54388c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f54389d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ r1 f54390e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ r1 f54391f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(MainTabActivity mainTabActivity, String str, String str2, r1 r1Var, r1 r1Var2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f54387b = mainTabActivity;
                this.f54388c = str;
                this.f54389d = str2;
                this.f54390e = r1Var;
                this.f54391f = r1Var2;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f54387b, this.f54388c, this.f54389d, this.f54390e, this.f54391f, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f54386a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                C1851m0 c1851m0V0 = this.f54387b.v0();
                if (c1851m0V0 != null) {
                    C1434o.c(c1851m0V0, nl.kruidvat.voordeelkaart.R.id.webFragment, WebFragment.INSTANCE.a(this.f54388c, this.f54389d, this.f54390e, this.f54391f), null, false, 12, null);
                }
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(String str, String str2, r1 r1Var, r1 r1Var2, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f54382c = str;
            this.f54383d = str2;
            this.f54384e = r1Var;
            this.f54385f = r1Var2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return MainTabActivity.this.new l(this.f54382c, this.f54383d, this.f54384e, this.f54385f, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((l) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54380a;
            if (i11 == 0) {
                v.b(obj);
                k2 k2VarC = e1.c();
                a aVar = new a(MainTabActivity.this, this.f54382c, this.f54383d, this.f54384e, this.f54385f, null);
                this.f54380a = 1;
                if (f70.i.g(k2VarC, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class m implements z30.a<nl.kruidvat.customer.app.core.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f54392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54393b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54394c;

        public m(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f54392a = componentCallbacks;
            this.f54393b = aVar;
            this.f54394c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, nl.kruidvat.customer.app.core.c] */
        @Override // z30.a
        public final nl.kruidvat.customer.app.core.c invoke() {
            ComponentCallbacks componentCallbacks = this.f54392a;
            return ej0.a.a(componentCallbacks).b(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), this.f54393b, this.f54394c);
        }
    }

    /* JADX INFO: compiled from: ComponentCallbackExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class n implements z30.a<fd0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentCallbacks f54395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54396b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54397c;

        public n(ComponentCallbacks componentCallbacks, uj0.a aVar, z30.a aVar2) {
            this.f54395a = componentCallbacks;
            this.f54396b = aVar;
            this.f54397c = aVar2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [fd0.c, java.lang.Object] */
        @Override // z30.a
        public final fd0.c invoke() {
            ComponentCallbacks componentCallbacks = this.f54395a;
            return ej0.a.a(componentCallbacks).b(kotlin.jvm.internal.o0.c(fd0.c.class), this.f54396b, this.f54397c);
        }
    }

    /* JADX INFO: compiled from: ActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class o implements z30.a<z0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f54398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54400c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54401d;

        public o(ComponentActivity componentActivity, uj0.a aVar, z30.a aVar2, z30.a aVar3) {
            this.f54398a = componentActivity;
            this.f54399b = aVar;
            this.f54400c = aVar2;
            this.f54401d = aVar3;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, pc0.z0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final z0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            ComponentActivity componentActivity = this.f54398a;
            uj0.a aVar = this.f54399b;
            z30.a aVar2 = this.f54400c;
            z30.a aVar3 = this.f54401d;
            ViewModelStore viewModelStore = componentActivity.getViewModelStore();
            if (aVar2 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar2.invoke()) == null) {
                defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(z0.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(componentActivity), aVar3, 4, null);
        }
    }

    /* JADX INFO: compiled from: ActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class p implements z30.a<rb0.r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f54402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54404c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54405d;

        public p(ComponentActivity componentActivity, uj0.a aVar, z30.a aVar2, z30.a aVar3) {
            this.f54402a = componentActivity;
            this.f54403b = aVar;
            this.f54404c = aVar2;
            this.f54405d = aVar3;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, rb0.r] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final rb0.r invoke() {
            CreationExtras defaultViewModelCreationExtras;
            ComponentActivity componentActivity = this.f54402a;
            uj0.a aVar = this.f54403b;
            z30.a aVar2 = this.f54404c;
            z30.a aVar3 = this.f54405d;
            ViewModelStore viewModelStore = componentActivity.getViewModelStore();
            if (aVar2 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar2.invoke()) == null) {
                defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(rb0.r.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(componentActivity), aVar3, 4, null);
        }
    }

    /* JADX INFO: compiled from: ActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class q implements z30.a<wd0.j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f54406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54408c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54409d;

        public q(ComponentActivity componentActivity, uj0.a aVar, z30.a aVar2, z30.a aVar3) {
            this.f54406a = componentActivity;
            this.f54407b = aVar;
            this.f54408c = aVar2;
            this.f54409d = aVar3;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, wd0.j] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final wd0.j invoke() {
            CreationExtras defaultViewModelCreationExtras;
            ComponentActivity componentActivity = this.f54406a;
            uj0.a aVar = this.f54407b;
            z30.a aVar2 = this.f54408c;
            z30.a aVar3 = this.f54409d;
            ViewModelStore viewModelStore = componentActivity.getViewModelStore();
            if (aVar2 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar2.invoke()) == null) {
                defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(wd0.j.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(componentActivity), aVar3, 4, null);
        }
    }

    /* JADX INFO: compiled from: ActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class r implements z30.a<nl.kruidvat.customer.app.ui.account.mycard.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f54410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54412c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54413d;

        public r(ComponentActivity componentActivity, uj0.a aVar, z30.a aVar2, z30.a aVar3) {
            this.f54410a = componentActivity;
            this.f54411b = aVar;
            this.f54412c = aVar2;
            this.f54413d = aVar3;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, nl.kruidvat.customer.app.ui.account.mycard.a] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final nl.kruidvat.customer.app.ui.account.mycard.a invoke() {
            CreationExtras defaultViewModelCreationExtras;
            ComponentActivity componentActivity = this.f54410a;
            uj0.a aVar = this.f54411b;
            z30.a aVar2 = this.f54412c;
            z30.a aVar3 = this.f54413d;
            ViewModelStore viewModelStore = componentActivity.getViewModelStore();
            if (aVar2 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar2.invoke()) == null) {
                defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.ui.account.mycard.a.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(componentActivity), aVar3, 4, null);
        }
    }

    /* JADX INFO: compiled from: ActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class s implements z30.a<h0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f54414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54415b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54416c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54417d;

        public s(ComponentActivity componentActivity, uj0.a aVar, z30.a aVar2, z30.a aVar3) {
            this.f54414a = componentActivity;
            this.f54415b = aVar;
            this.f54416c = aVar2;
            this.f54417d = aVar3;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, fc0.h0] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0 invoke() {
            CreationExtras defaultViewModelCreationExtras;
            ComponentActivity componentActivity = this.f54414a;
            uj0.a aVar = this.f54415b;
            z30.a aVar2 = this.f54416c;
            z30.a aVar3 = this.f54417d;
            ViewModelStore viewModelStore = componentActivity.getViewModelStore();
            if (aVar2 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar2.invoke()) == null) {
                defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(h0.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(componentActivity), aVar3, 4, null);
        }
    }

    /* JADX INFO: compiled from: ActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class t implements z30.a<x> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f54418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54420c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54421d;

        public t(ComponentActivity componentActivity, uj0.a aVar, z30.a aVar2, z30.a aVar3) {
            this.f54418a = componentActivity;
            this.f54419b = aVar;
            this.f54420c = aVar2;
            this.f54421d = aVar3;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, xd0.x] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final x invoke() {
            CreationExtras defaultViewModelCreationExtras;
            ComponentActivity componentActivity = this.f54418a;
            uj0.a aVar = this.f54419b;
            z30.a aVar2 = this.f54420c;
            z30.a aVar3 = this.f54421d;
            ViewModelStore viewModelStore = componentActivity.getViewModelStore();
            if (aVar2 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar2.invoke()) == null) {
                defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(x.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(componentActivity), aVar3, 4, null);
        }
    }

    /* JADX INFO: compiled from: ActivityVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class u implements z30.a<qc0.r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f54422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ uj0.a f54423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a f54424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f54425d;

        public u(ComponentActivity componentActivity, uj0.a aVar, z30.a aVar2, z30.a aVar3) {
            this.f54422a = componentActivity;
            this.f54423b = aVar;
            this.f54424c = aVar2;
            this.f54425d = aVar3;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.d1, qc0.r] */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final qc0.r invoke() {
            CreationExtras defaultViewModelCreationExtras;
            ComponentActivity componentActivity = this.f54422a;
            uj0.a aVar = this.f54423b;
            z30.a aVar2 = this.f54424c;
            z30.a aVar3 = this.f54425d;
            ViewModelStore viewModelStore = componentActivity.getViewModelStore();
            if (aVar2 == null || (defaultViewModelCreationExtras = (CreationExtras) aVar2.invoke()) == null) {
                defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
            }
            return dk0.b.c(kotlin.jvm.internal.o0.c(qc0.r.class), viewModelStore, null, defaultViewModelCreationExtras, aVar, ej0.a.a(componentActivity), aVar3, 4, null);
        }
    }

    public MainTabActivity() {
        l30.q qVar = l30.q.NONE;
        this.mainViewModel = l30.n.a(qVar, new o(this, null, null, null));
        this.catalogViewModel = l30.n.a(qVar, new p(this, null, null, null));
        this.barcodeScanViewModel = l30.n.a(qVar, new q(this, null, null, null));
        this.myCardViewModel = l30.n.a(qVar, new r(this, null, null, null));
        this.becomeMemberViewModel = l30.n.a(qVar, new s(this, null, null, null));
        this.splashViewModel = l30.n.a(qVar, new t(this, null, null, null));
        this.maintenanceViewModel = l30.n.a(qVar, new u(this, null, null, null));
        l30.q qVar2 = l30.q.SYNCHRONIZED;
        this.urlManager = l30.n.a(qVar2, new m(this, null, null));
        this.adyenManager = l30.n.a(qVar2, new n(this, null, null));
        this.navController = l30.n.b(new z30.a() { // from class: pc0.c0
            @Override // z30.a
            public final Object invoke() {
                return MainTabActivity.L0(this.f61226a);
            }
        });
        this.events = new b();
        this.tabNavOptions = l30.n.b(new z30.a() { // from class: pc0.d0
            @Override // z30.a
            public final Object invoke() {
                return MainTabActivity.J1();
            }
        });
        this.notificationsAsked = new AtomicBoolean(false);
        this.notificationsPermissionLauncher = registerForActivityResult(new androidx.view.result.contract.b(), new ActivityResultCallback() { // from class: pc0.e0
            @Override // androidx.view.result.ActivityResultCallback
            public final void a(Object obj) {
                MainTabActivity.M0(((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A0(LoginState.Error error, MainTabActivity mainTabActivity) {
        Integer destination = error.getDestination();
        if (destination != null) {
            int iIntValue = destination.intValue();
            C1851m0 c1851m0V0 = mainTabActivity.v0();
            if (c1851m0V0 != null) {
                c1851m0V0.J(iIntValue);
            }
        }
        return j0.f45804a;
    }

    private final void B0(Intent intent) {
        String string;
        String string2;
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras == null || (string = extras.getString("notification_message_id")) == null || (string2 = extras.getString("notification_delivery_id")) == null) {
            return;
        }
        f70.k.d(C1418y.a(this), e1.b(), null, new c(string, string2, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C0(x.c nav, final C1876s1 navHostController) {
        if (nav instanceof x.c.d) {
            return;
        }
        if (nav instanceof x.c.ShowQueue) {
            w0().R();
            return;
        }
        if (nav instanceof x.c.ShowLoyaltyQueue) {
            lk0.a.INSTANCE.a("QueueState - LOYALTY", new Object[0]);
            new vd0.e(((x.c.ShowLoyaltyQueue) nav).getUser(), new z30.l() { // from class: pc0.w
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return MainTabActivity.D0(this.f61312a, (androidx.fragment.app.o) obj);
                }
            }).show(getSupportFragmentManager(), "LoyaltyQueueWallDialogFragment");
        } else {
            if (!(nav instanceof x.c.b)) {
                throw new NoWhenBranchMatchedException();
            }
            pe0.b.f61408a.k(this, new z30.l() { // from class: pc0.x
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return MainTabActivity.E0(this.f61313a, navHostController, ((Boolean) obj).booleanValue());
                }
            }, new z30.a() { // from class: pc0.y
                @Override // z30.a
                public final Object invoke() {
                    return MainTabActivity.F0(this.f61319a, navHostController);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D0(MainTabActivity mainTabActivity, androidx.fragment.app.o dialog) {
        kotlin.jvm.internal.s.i(dialog, "dialog");
        dialog.dismiss();
        mainTabActivity.w0().R();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E0(MainTabActivity mainTabActivity, C1876s1 c1876s1, boolean z11) {
        mainTabActivity.H0(c1876s1);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F0(MainTabActivity mainTabActivity, C1876s1 c1876s1) {
        mainTabActivity.H0(c1876s1);
        return j0.f45804a;
    }

    public static /* synthetic */ void F1(MainTabActivity mainTabActivity, String str, String str2, r1 r1Var, r1 r1Var2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            r1Var = null;
        }
        if ((i11 & 8) != 0) {
            r1Var2 = null;
        }
        mainTabActivity.E1(str, str2, r1Var, r1Var2);
    }

    private final boolean G0(Intent intent) {
        Bundle extras = intent.getExtras();
        if (!kotlin.jvm.internal.s.e(extras != null ? extras.getString(je0.c.INSTANCE.b().getName()) : null, je0.c.INSTANCE.a())) {
            return false;
        }
        User user = KVApp.INSTANCE.getUser();
        Boolean loyalty = user != null ? user.getLoyalty() : null;
        if (kotlin.jvm.internal.s.e(loyalty, Boolean.TRUE)) {
            z0.e0(s0(), false, 1, null);
        } else if (kotlin.jvm.internal.s.e(loyalty, Boolean.FALSE)) {
            C1851m0 c1851m0V0 = v0();
            if (c1851m0V0 != null) {
                c1851m0V0.K(nl.kruidvat.voordeelkaart.R.id.becomeMemberFragment, BecomeMemberFragment.Companion.b(BecomeMemberFragment.INSTANCE, j.f.f23723a, null, 2, null));
            }
        } else {
            m1();
        }
        return true;
    }

    private final void G1(Intent intent, boolean skipDeepLink) {
        String dataString;
        FragmentManager childFragmentManager;
        List<Fragment> listY0;
        String stringExtra;
        lk0.a.INSTANCE.h("MainTabActivity").a("services initialized: %s", Boolean.valueOf(KVApp.INSTANCE.get().areServicesInitialized()));
        n0();
        B0(intent);
        G("MainTabActivity", "onNewIntent() intent=" + intent);
        j0 j0Var = null;
        G("MainTabActivity", "onNewIntent() intent.extras=" + (intent != null ? intent.getExtras() : null));
        G("MainTabActivity", "onNewIntent() intent.dataString=" + (intent != null ? intent.getDataString() : null));
        if (intent == null || !G0(intent)) {
            if (intent != null && (stringExtra = intent.getStringExtra("notification_event_click_text")) != null) {
                e90.a aVar = e90.a.f25306a;
                s80.d dVar = s80.d.COUNTDOWN;
                String stringExtra2 = intent.getStringExtra("notification_event_namr");
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                aVar.a(new s80.e(stringExtra2, stringExtra, dVar, "page"));
            }
            if (intent != null && (dataString = intent.getDataString()) != null) {
                if (KVUtils.f52869a.i(this, dataString)) {
                    Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(nl.kruidvat.voordeelkaart.R.id.nav_host_container);
                    if (fragmentFindFragmentById != null && (childFragmentManager = fragmentFindFragmentById.getChildFragmentManager()) != null && (listY0 = childFragmentManager.y0()) != null && ((Fragment) kotlin.collections.u.u0(listY0)) != null) {
                        b1(dataString);
                        return;
                    }
                } else {
                    if (skipDeepLink) {
                        return;
                    }
                    I0(intent);
                    j0Var = j0.f45804a;
                }
                if (j0Var != null) {
                    return;
                }
            }
            if (skipDeepLink) {
                return;
            }
            I0(intent);
        }
    }

    private final void H0(C1851m0 navHostController) {
        VersionChecker versionChecker = VersionCheckerExtKt.getVersionChecker(this);
        if (versionChecker == null || !versionChecker.getVisibleAlert()) {
            s0().W();
            s0().b0();
            c.a aVar = c.a.INSTANCE;
            C1886v1.a aVar2 = new C1886v1.a();
            aVar2.h(kotlin.jvm.internal.o0.c(c.b.class), true, false);
            C1851m0.S(navHostController, aVar, aVar2.a(), null, 4, null);
            f70.k.d(C1418y.a(this), null, null, new d(null), 3, null);
            f70.k.d(C1418y.a(this), null, null, new e(null), 3, null);
            Intent intent = getIntent();
            if (intent != null) {
                s0().Z(intent);
            }
            f70.k.d(C1418y.a(this), null, null, new f(null), 3, null);
        }
    }

    static /* synthetic */ void H1(MainTabActivity mainTabActivity, Intent intent, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        mainTabActivity.G1(intent, z11);
    }

    private final void I0(Intent intent) {
        String str;
        boolean zE;
        if (intent != null && (stringExtra = intent.getDataString()) != null) {
            str = stringExtra;
        } else if (intent != null) {
            String stringExtra = intent.getStringExtra("DEEP_LINK");
            str = stringExtra;
        } else {
            str = null;
        }
        G("MainTabActivity", "launchDeepLinkIfNeeded() deepLink=" + str);
        if (str == null || str.length() == 0) {
            G1(intent, true);
            return;
        }
        s0().V();
        KVApp.Companion companion = KVApp.INSTANCE;
        String str2 = (String) companion.get().E(aa0.a.ChangePasswordUrl);
        if (str2 == null) {
            str2 = "";
        }
        if (x60.r.b0(str, str2, false, 2, null)) {
            new yb0.e((String) x60.r.P0(str, new String[]{"?"}, false, 0, 6, null).get(1), new z30.a() { // from class: pc0.z
                @Override // z30.a
                public final Object invoke() {
                    return MainTabActivity.J0(this.f61321a);
                }
            }, new z30.l() { // from class: pc0.a0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return MainTabActivity.K0(this.f61218a, ((Boolean) obj).booleanValue());
                }
            }).show(getSupportFragmentManager(), "ChangePasswordDialog");
            return;
        }
        String str3 = (String) companion.a(this, aa0.a.AddToCartUrl);
        if (str3 == null) {
            str3 = "";
        }
        if (x60.r.b0(str, str3, false, 2, null)) {
            c1(j7.c.b(z.a("addToCartUrl", str)));
            return;
        }
        if (x60.r.V(str, "http", false, 2, null)) {
            String str4 = (String) companion.a(this, aa0.a.BaseUrl);
            String str5 = str4 != null ? str4 : "";
            try {
                zE = kotlin.jvm.internal.s.e(Uri.parse(str5).getHost(), Uri.parse(str).getHost());
            } catch (Exception unused) {
                zE = false;
            }
            if (!x60.r.V(str, str5, false, 2, null) || !zE) {
                lk0.a.INSTANCE.h("MainTabActivity").b("launchDeepLinkIfNeeded() [INVALID DEEP LINK] deepLink=" + str, new Object[0]);
                return;
            }
        }
        nl.kruidvat.customer.app.core.c.y(y0(), this, str, null, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J0(MainTabActivity mainTabActivity) {
        C1851m0 c1851m0V0 = mainTabActivity.v0();
        if (c1851m0V0 != null) {
            c1851m0V0.J(nl.kruidvat.voordeelkaart.R.id.resetPasswordFragment);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1886v1.a J1() {
        return C1434o.f(new C1886v1.a().d(true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K0(MainTabActivity mainTabActivity, boolean z11) {
        C1851m0 c1851m0V0 = mainTabActivity.v0();
        if (c1851m0V0 != null) {
            c1851m0V0.O(b80.a.INSTANCE.d(z11));
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K1() {
        w0().T();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1851m0 L0(MainTabActivity mainTabActivity) {
        try {
            Fragment fragmentFindFragmentById = mainTabActivity.getSupportFragmentManager().findFragmentById(nl.kruidvat.voordeelkaart.R.id.nav_host_container);
            NavHostFragment navHostFragment = fragmentFindFragmentById instanceof NavHostFragment ? (NavHostFragment) fragmentFindFragmentById : null;
            if (navHostFragment != null) {
                return navHostFragment.y();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 N0(final MainTabActivity mainTabActivity, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(885473038, i11, -1, "nl.kruidvat.customer.app.ui.main.MainTabActivity.onCreate.<anonymous> (MainTabActivity.kt:218)");
            }
            final C1876s1 c1876s1B = g9.t.b(new AbstractC1837i2[0], interfaceC3901q, 0);
            c.b bVar = c.b.INSTANCE;
            z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> lVarH = g9.h();
            z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> lVarI = g9.i();
            z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> lVarJ = g9.j();
            z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> lVarK = g9.k();
            boolean zG = interfaceC3901q.G(mainTabActivity) | interfaceC3901q.G(c1876s1B);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: pc0.f0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return MainTabActivity.O0(this.f61227a, c1876s1B, (C1864p1) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            s0.u(c1876s1B, bVar, null, null, null, null, lVarH, lVarI, lVarJ, lVarK, null, (z30.l) objE, interfaceC3901q, 920125440, 0, 1084);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 O0(final MainTabActivity mainTabActivity, final C1876s1 c1876s1, C1864p1 NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        h4.f fVarC = h4.m.c(-851001329, true, new z30.r() { // from class: pc0.h0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return MainTabActivity.P0(this.f61238a, c1876s1, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        });
        g9.s.a(NavHost, kotlin.jvm.internal.o0.c(c.b.class), r0.i(), kotlin.collections.u.n(), null, null, null, null, null, fVarC);
        h4.f fVarC2 = h4.m.c(-1540090810, true, new z30.r() { // from class: pc0.i0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return MainTabActivity.Y0(this.f61241a, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        });
        g9.s.a(NavHost, kotlin.jvm.internal.o0.c(c.a.class), r0.i(), kotlin.collections.u.n(), null, null, null, null, null, fVarC2);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 P0(final MainTabActivity mainTabActivity, C1876s1 c1876s1, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-851001329, i11, -1, "nl.kruidvat.customer.app.ui.main.MainTabActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainTabActivity.kt:230)");
        }
        InterfaceC3928t5 interfaceC3928t5C = v8.a.c(mainTabActivity.w0().G(), null, null, null, interfaceC3901q, 0, 7);
        InterfaceC3928t5 interfaceC3928t5B = v8.a.b(UserRepository.INSTANCE.getUserState(), UserState.Loading.INSTANCE, null, null, null, interfaceC3901q, 0, 14);
        InterfaceC3928t5 interfaceC3928t5C2 = v8.a.c(mainTabActivity.t0().t(), null, null, null, interfaceC3901q, 0, 7);
        InterfaceC3928t5 interfaceC3928t5C3 = v8.a.c(mainTabActivity.w0().H(), null, null, null, interfaceC3901q, 0, 7);
        InterfaceC3928t5 interfaceC3928t5B2 = v8.a.b(mainTabActivity.w0().F(), x.c.d.f87296a, null, null, null, interfaceC3901q, 48, 14);
        x.c cVarU0 = U0(interfaceC3928t5B2);
        boolean zX = interfaceC3901q.X(interfaceC3928t5B2) | interfaceC3901q.G(mainTabActivity) | interfaceC3901q.G(c1876s1);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = mainTabActivity.new i(c1876s1, interfaceC3928t5B2, null);
            interfaceC3901q.w(objE);
        }
        C3833g1.f(cVarU0, (z30.p) objE, interfaceC3901q, 0);
        o4.m mVarC = s4.c(o4.m.INSTANCE, z4.c(o4.INSTANCE, interfaceC3901q, 6));
        x.d dVarQ0 = Q0(interfaceC3928t5C);
        UserState userStateR0 = R0(interfaceC3928t5B);
        MaintenanceUiState maintenanceUiStateS0 = S0(interfaceC3928t5C2);
        Double d11 = (Double) KVApp.INSTANCE.get().E(aa0.a.SplashDisplayInfoDelayMillis);
        long jDoubleValue = d11 != null ? (long) d11.doubleValue() : 5000L;
        WaitingRoomManagerState waitingRoomManagerStateT0 = T0(interfaceC3928t5C3);
        boolean zG = interfaceC3901q.G(mainTabActivity);
        Object objE2 = interfaceC3901q.E();
        if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.a() { // from class: pc0.j0
                @Override // z30.a
                public final Object invoke() {
                    return MainTabActivity.V0(this.f61243a);
                }
            };
            interfaceC3901q.w(objE2);
        }
        z30.a aVar = (z30.a) objE2;
        boolean zG2 = interfaceC3901q.G(mainTabActivity);
        Object objE3 = interfaceC3901q.E();
        if (zG2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new z30.l() { // from class: pc0.r
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return MainTabActivity.W0(this.f61274a, (String) obj);
                }
            };
            interfaceC3901q.w(objE3);
        }
        z30.l lVar = (z30.l) objE3;
        boolean zG3 = interfaceC3901q.G(mainTabActivity);
        Object objE4 = interfaceC3901q.E();
        if (zG3 || objE4 == InterfaceC3901q.INSTANCE.a()) {
            objE4 = new z30.a() { // from class: pc0.s
                @Override // z30.a
                public final Object invoke() {
                    return MainTabActivity.X0(this.f61275a);
                }
            };
            interfaceC3901q.w(objE4);
        }
        w.g(dVarQ0, mVarC, userStateR0, jDoubleValue, maintenanceUiStateS0, waitingRoomManagerStateT0, aVar, lVar, (z30.a) objE4, interfaceC3901q, WaitingRoomManagerState.$stable << 15, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    private static final x.d Q0(InterfaceC3928t5<? extends x.d> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final UserState R0(InterfaceC3928t5<? extends UserState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final MaintenanceUiState S0(InterfaceC3928t5<MaintenanceUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final WaitingRoomManagerState T0(InterfaceC3928t5<? extends WaitingRoomManagerState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x.c U0(InterfaceC3928t5<? extends x.c> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 V0(MainTabActivity mainTabActivity) {
        mainTabActivity.w0().E();
        mainTabActivity.recreate();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 W0(MainTabActivity mainTabActivity, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        mainTabActivity.y0().F(mainTabActivity, it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 X0(MainTabActivity mainTabActivity) {
        mainTabActivity.w0().N();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Y0(final MainTabActivity mainTabActivity, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-1540090810, i11, -1, "nl.kruidvat.customer.app.ui.main.MainTabActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainTabActivity.kt:267)");
        }
        C3480r9.c(s4.c(o4.m.INSTANCE, z4.c(o4.INSTANCE, interfaceC3901q, 6)), null, 0L, 0L, 0.0f, 0.0f, null, h4.m.e(1057442337, true, new z30.p() { // from class: pc0.t
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return MainTabActivity.Z0(this.f61290a, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }, interfaceC3901q, 54), interfaceC3901q, 12582912, R.styleable.AppCompatTheme_windowNoTitle);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 Z0(MainTabActivity mainTabActivity, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1057442337, i11, -1, "nl.kruidvat.customer.app.ui.main.MainTabActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainTabActivity.kt:270)");
            }
            pc0.o.i(mainTabActivity, mainTabActivity.v0(), mainTabActivity.s0(), mainTabActivity.r0(), mainTabActivity.p0(), mainTabActivity.u0(), mainTabActivity.q0(), interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 a1(MainTabActivity mainTabActivity) {
        mainTabActivity.w0().S();
        return j0.f45804a;
    }

    private final void b1(String deeplink) {
        d1(this, null, 1, null);
        Bundle bundleB = WebFragment.Companion.b(WebFragment.INSTANCE, deeplink, null, null, null, 14, null);
        C1851m0 c1851m0V0 = v0();
        if (c1851m0V0 != null) {
            c1851m0V0.K(nl.kruidvat.voordeelkaart.R.id.webFragment, bundleB);
        }
    }

    public static /* synthetic */ void d1(MainTabActivity mainTabActivity, Bundle bundle, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bundle = j7.c.a();
        }
        mainTabActivity.c1(bundle);
    }

    public static /* synthetic */ void g1(MainTabActivity mainTabActivity, String str, Integer num, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            num = null;
        }
        mainTabActivity.f1(str, num);
    }

    public static /* synthetic */ void i1(MainTabActivity mainTabActivity, Bundle bundle, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bundle = j7.c.a();
        }
        mainTabActivity.h1(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(xs.b bVar, MainTabActivity mainTabActivity, sr.j task) {
        kotlin.jvm.internal.s.i(task, "task");
        if (task.p()) {
            sr.j<Void> jVarB = bVar.b(mainTabActivity, (xs.a) task.l());
            kotlin.jvm.internal.s.h(jVarB, "launchReviewFlow(...)");
            jVarB.d(new sr.e() { // from class: pc0.v
                @Override // sr.e
                public final void a(sr.j jVar) {
                    MainTabActivity.l0(jVar);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void k1(MainTabActivity mainTabActivity, String str, z30.l lVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            lVar = null;
        }
        mainTabActivity.j1(str, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(sr.j jVar) {
        kotlin.jvm.internal.s.i(jVar, "<unused var>");
    }

    private final void n0() {
        s0().L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n1() {
        C1851m0 c1851m0V0 = v0();
        if (c1851m0V0 != null) {
            c1851m0V0.L(nl.kruidvat.voordeelkaart.R.id.maintenanceFragment, null, C1886v1.a.k(new C1886v1.a().d(true), nl.kruidvat.voordeelkaart.R.id.homeFragment, true, false, 4, null).a());
        }
    }

    private final fd0.c o0() {
        return (fd0.c) this.adyenManager.getValue();
    }

    private final wd0.j p0() {
        return (wd0.j) this.barcodeScanViewModel.getValue();
    }

    public static /* synthetic */ void p1(MainTabActivity mainTabActivity, Product product, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            product = null;
        }
        mainTabActivity.o1(product);
    }

    private final h0 q0() {
        return (h0) this.becomeMemberViewModel.getValue();
    }

    private final rb0.r r0() {
        return (rb0.r) this.catalogViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final z0 s0() {
        return (z0) this.mainViewModel.getValue();
    }

    private final qc0.r t0() {
        return (qc0.r) this.maintenanceViewModel.getValue();
    }

    private final nl.kruidvat.customer.app.ui.account.mycard.a u0() {
        return (nl.kruidvat.customer.app.ui.account.mycard.a) this.myCardViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C1851m0 v0() {
        return (C1851m0) this.navController.getValue();
    }

    public static /* synthetic */ void v1(MainTabActivity mainTabActivity, String str, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        mainTabActivity.u1(str, z11, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final x w0() {
        return (x) this.splashViewModel.getValue();
    }

    private final C1886v1.a x0() {
        return (C1886v1.a) this.tabNavOptions.getValue();
    }

    public static /* synthetic */ void y1(MainTabActivity mainTabActivity, ra0.c cVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cVar = null;
        }
        mainTabActivity.x1(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z0(LoginState loginState) {
        l30.s<Integer, Integer> sVarA;
        C1851m0 c1851m0V0;
        C1851m0 c1851m0V02;
        lk0.a.INSTANCE.h("loginState").a(loginState.toString(), new Object[0]);
        da0.j origin = loginState.getOrigin();
        da0.j destination = loginState.getDestination();
        Boolean isSuccessful = loginState.getIsSuccessful();
        Boolean bool = Boolean.TRUE;
        C1886v1 c1886v1A = null;
        if (!kotlin.jvm.internal.s.e(isSuccessful, bool) && (destination instanceof j.C0331j)) {
            s0().a0(null);
            C1851m0 c1851m0V03 = v0();
            if (c1851m0V03 != null) {
                c1851m0V03.V();
            }
            C1851m0 c1851m0V04 = v0();
            if (c1851m0V04 != null) {
                C1434o.c(c1851m0V04, nl.kruidvat.voordeelkaart.R.id.welcomeFragment, null, null, false, 12, null);
                return;
            }
            return;
        }
        if (!kotlin.jvm.internal.s.e(loginState.getIsSuccessful(), bool)) {
            final LoginState.Error error = loginState.getError();
            if (error == null || (sVarA = error.a()) == null) {
                return;
            }
            te0.b.INSTANCE.b(this, error.getTitle(), error.getMessage(), sVarA.c().intValue(), sVarA.d().intValue(), new z30.a() { // from class: pc0.g0
                @Override // z30.a
                public final Object invoke() {
                    return MainTabActivity.A0(error, this);
                }
            });
            return;
        }
        KruidvatFirebaseMessagingService.INSTANCE.b(this);
        if (destination instanceof j.f) {
            if (!kotlin.jvm.internal.s.e(origin, j.C0331j.f23731a)) {
                l1(true);
                return;
            }
            C1851m0 c1851m0V05 = v0();
            if (c1851m0V05 != null) {
                C1434o.c(c1851m0V05, nl.kruidvat.voordeelkaart.R.id.homeFragment, null, C1886v1.a.k(new C1886v1.a().d(true), nl.kruidvat.voordeelkaart.R.id.welcomeFragment, true, false, 4, null), false, 8, null);
                return;
            }
            return;
        }
        if (destination instanceof j.d) {
            if (kotlin.jvm.internal.s.e(origin, j.C0331j.f23731a) && (c1851m0V02 = v0()) != null) {
                C1434o.c(c1851m0V02, nl.kruidvat.voordeelkaart.R.id.homeFragment, null, C1886v1.a.k(new C1886v1.a().d(true), nl.kruidvat.voordeelkaart.R.id.welcomeFragment, true, false, 4, null), false, 8, null);
            }
            C1851m0 c1851m0V06 = v0();
            if (c1851m0V06 != null) {
                Bundle bundleB = PromoteClubFragment.Companion.b(PromoteClubFragment.INSTANCE, origin, null, 2, null);
                if (origin instanceof j.c) {
                    c1886v1A = C1886v1.a.k(new C1886v1.a(), nl.kruidvat.voordeelkaart.R.id.cartFragment, false, false, 4, null).a();
                } else if (origin instanceof j.a) {
                    c1886v1A = C1886v1.a.k(new C1886v1.a(), nl.kruidvat.voordeelkaart.R.id.accountFragment, false, false, 4, null).a();
                } else if (origin instanceof j.i) {
                    c1886v1A = C1886v1.a.k(new C1886v1.a(), nl.kruidvat.voordeelkaart.R.id.productDetailFragment, false, false, 4, null).a();
                }
                c1851m0V06.L(nl.kruidvat.voordeelkaart.R.id.promoteClubFragment, bundleB, c1886v1A);
                return;
            }
            return;
        }
        if (destination instanceof j.e) {
            C1851m0 c1851m0V07 = v0();
            if (c1851m0V07 != null) {
                c1851m0V07.W(nl.kruidvat.voordeelkaart.R.id.engagementFragment, false);
                return;
            }
            return;
        }
        if (origin instanceof j.k) {
            C1851m0 c1851m0V08 = v0();
            if (c1851m0V08 != null) {
                c1851m0V08.W(nl.kruidvat.voordeelkaart.R.id.registrationFragment, true);
                return;
            }
            return;
        }
        if (origin instanceof j.a) {
            C1851m0 c1851m0V09 = v0();
            if (c1851m0V09 != null) {
                c1851m0V09.W(nl.kruidvat.voordeelkaart.R.id.homeFragment, false);
                return;
            }
            return;
        }
        if (origin instanceof j.c) {
            C1851m0 c1851m0V010 = v0();
            if (c1851m0V010 != null) {
                c1851m0V010.W(nl.kruidvat.voordeelkaart.R.id.cartFragment, false);
                return;
            }
            return;
        }
        if (origin instanceof j.i) {
            C1851m0 c1851m0V011 = v0();
            if (c1851m0V011 != null) {
                c1851m0V011.W(nl.kruidvat.voordeelkaart.R.id.productDetailFragment, false);
                return;
            }
            return;
        }
        C1851m0 c1851m0V012 = v0();
        if ((c1851m0V012 == null || !c1851m0V012.W(nl.kruidvat.voordeelkaart.R.id.homeFragment, false)) && (c1851m0V0 = v0()) != null) {
            c1851m0V0.J(nl.kruidvat.voordeelkaart.R.id.homeFragment);
        }
    }

    public final void A1(da0.j origin) {
        C1851m0 c1851m0V0 = v0();
        if (c1851m0V0 != null) {
            C1434o.c(c1851m0V0, nl.kruidvat.voordeelkaart.R.id.registrationFragment, RegistrationFragment.Companion.b(RegistrationFragment.INSTANCE, origin, null, 2, null), null, false, 12, null);
        }
    }

    public final void B1() {
        C1851m0 c1851m0V0;
        s0().a0(pc0.p.SEARCH);
        C1851m0 c1851m0V02 = v0();
        if ((c1851m0V02 == null || !c1851m0V02.W(nl.kruidvat.voordeelkaart.R.id.catalogFragment, false)) && (c1851m0V0 = v0()) != null) {
            c1851m0V0.L(nl.kruidvat.voordeelkaart.R.id.catalogFragment, null, x0().a());
        }
    }

    public final void C1() {
        C1851m0 c1851m0V0 = v0();
        if (c1851m0V0 != null) {
            c1851m0V0.L(nl.kruidvat.voordeelkaart.R.id.productListFragment, ProductListFragment.f54637e.a(new ProductListParams(PLPType.SEARCH, null, null, null, null, null, false, true, null, 382, null)), C1434o.f(new C1886v1.a()).d(true).a());
        }
    }

    public final void D1(String searchTerm) {
        kotlin.jvm.internal.s.i(searchTerm, "searchTerm");
        C1851m0 c1851m0V0 = v0();
        if (c1851m0V0 != null) {
            c1851m0V0.L(nl.kruidvat.voordeelkaart.R.id.productListFragment, ProductListFragment.f54637e.a(new ProductListParams(PLPType.SEARCH, null, null, null, searchTerm, null, false, true, null, 366, null)), C1434o.f(new C1886v1.a()).d(true).a());
        }
    }

    public final void E1(String url, String title, r1 titleColor, r1 backgroundColor) {
        kotlin.jvm.internal.s.i(url, "url");
        f70.k.d(C1418y.a(this), null, null, new l(url, title, titleColor, backgroundColor, null), 3, null);
    }

    public final void I1() {
        s0().g0();
    }

    @Override // eg.m
    public void a(eg.n sessionDropInResult) {
        lk0.a.INSTANCE.h("OnDropInResult").a(String.valueOf(sessionDropInResult), new Object[0]);
        b0<eg.n> b0VarJ = o0().j();
        while (!b0VarJ.d(b0VarJ.getValue(), sessionDropInResult)) {
        }
    }

    public final void c1(Bundle args) {
        s0().a0(pc0.p.CART);
        C1851m0 c1851m0V0 = v0();
        if (c1851m0V0 != null) {
            c1851m0V0.L(nl.kruidvat.voordeelkaart.R.id.cartFragment, args, x0().a());
        }
    }

    public final void e1(String digitalSavingsUrl) {
        C1851m0 c1851m0V0;
        m1();
        if (digitalSavingsUrl == null || (c1851m0V0 = v0()) == null) {
            return;
        }
        C1434o.c(c1851m0V0, nl.kruidvat.voordeelkaart.R.id.digitalSavingsFragment, DigitalSavingsFragment.INSTANCE.a(digitalSavingsUrl), null, false, 12, null);
    }

    public final void f1(String url, Integer navigateTo) {
        kotlin.jvm.internal.s.i(url, "url");
        if (navigateTo != null) {
            int iIntValue = navigateTo.intValue();
            C1851m0 c1851m0V0 = v0();
            if (c1851m0V0 != null) {
                C1434o.c(c1851m0V0, iIntValue, null, C1886v1.a.k(new C1886v1.a().d(true), nl.kruidvat.voordeelkaart.R.id.welcomeFragment, true, false, 4, null), false, 8, null);
            }
        }
        C1851m0 c1851m0V02 = v0();
        if (c1851m0V02 != null) {
            C1434o.c(c1851m0V02, nl.kruidvat.voordeelkaart.R.id.engagementFragment, EngagementWebFragment.INSTANCE.a(url), null, false, 12, null);
        }
    }

    public final void h1(Bundle args) {
        s0().a0(pc0.p.FOLDER);
        C1851m0 c1851m0V0 = v0();
        if (c1851m0V0 != null) {
            c1851m0V0.L(nl.kruidvat.voordeelkaart.R.id.folderFragment, args, x0().a());
        }
    }

    public final void j0() {
        if (kotlin.jvm.internal.s.e(KVApp.INSTANCE.get().E(aa0.a.EnableAppReview), Boolean.TRUE)) {
            final xs.b bVarA = xs.c.a(this);
            kotlin.jvm.internal.s.h(bVarA, "create(...)");
            sr.j<xs.a> jVarA = bVarA.a();
            kotlin.jvm.internal.s.h(jVarA, "requestReviewFlow(...)");
            jVarA.d(new sr.e() { // from class: pc0.u
                @Override // sr.e
                public final void a(sr.j jVar) {
                    MainTabActivity.k0(bVarA, this, jVar);
                }
            });
        }
    }

    public final void j1(String url, z30.l<? super Boolean, j0> onNavigate) {
        kotlin.jvm.internal.s.i(url, "url");
        f70.k.d(C1418y.a(this), e1.b(), null, new j(url, onNavigate, this, null), 2, null);
    }

    public final void l1(boolean resetStack) {
        C1851m0 c1851m0V0;
        C1851m0 c1851m0V02;
        if (resetStack && (c1851m0V0 = v0()) != null && !c1851m0V0.W(nl.kruidvat.voordeelkaart.R.id.welcomeFragment, true) && (c1851m0V02 = v0()) != null) {
            c1851m0V02.W(nl.kruidvat.voordeelkaart.R.id.registrationFragment, true);
        }
        s0().a0(pc0.p.HOME);
        C1851m0 c1851m0V03 = v0();
        if (c1851m0V03 != null) {
            c1851m0V03.L(nl.kruidvat.voordeelkaart.R.id.homeFragment, null, x0().a());
        }
    }

    public final void m0() {
        if (Build.VERSION.SDK_INT < 33 || this.notificationsAsked.getAndSet(true) || b7.a.a(this, "android.permission.POST_NOTIFICATIONS") == 0) {
            return;
        }
        this.notificationsPermissionLauncher.a("android.permission.POST_NOTIFICATIONS");
    }

    public final void m1() {
        s0().a0(pc0.p.CLUB);
        C1851m0 c1851m0V0 = v0();
        if (c1851m0V0 != null) {
            c1851m0V0.L(nl.kruidvat.voordeelkaart.R.id.myKruidvatFragment, null, x0().a());
        }
    }

    public final void o1(Product product) {
        String ean;
        List listP0;
        String str = null;
        String str2 = (product == null || (ean = product.getEan()) == null || (listP0 = x60.r.P0(ean, new String[]{","}, false, 0, 6, null)) == null) ? null : (String) kotlin.collections.u.u0(listP0);
        if (str2 == null) {
            str = (String) KVApp.INSTANCE.get().E(aa0.a.MedGuideUrl);
        } else {
            String str3 = (String) KVApp.INSTANCE.get().E(aa0.a.MedGuideProductUrl);
            if (str3 != null) {
                str = str3 + str2;
            }
        }
        if (str != null) {
            E1(str, getString(nl.kruidvat.voordeelkaart.R.string.medguide_screen_title), r1.j(ce0.a.t0()), r1.j(ce0.a.L()));
        }
    }

    @Override // androidx.fragment.app.u, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 999) {
            if (resultCode == -1) {
                lk0.a.INSTANCE.a("Google Wallet: pass saved successfully", new Object[0]);
                return;
            }
            if (resultCode == 0) {
                lk0.a.INSTANCE.a("Google Wallet: save canceled by user", new Object[0]);
            } else if (resultCode != 2) {
                lk0.a.INSTANCE.b("Google Wallet: unexpected resultCode=%s", Integer.valueOf(resultCode));
            } else {
                lk0.a.INSTANCE.b("Google Wallet SAVE_ERROR: %s", data != null ? data.getStringExtra("extra_api_error_message") : null);
            }
        }
    }

    @Override // pa0.a, androidx.fragment.app.u, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        me0.a aVar = null;
        androidx.view.q.c(this, null, null, 3, null);
        WebView.setWebContentsDebuggingEnabled(false);
        KVApp.INSTANCE.get().registerListener(this.events);
        o0().m(eg.d.a(this, this));
        i70.i.K(i70.i.P(C1426g.c(this), new g(null)), C1418y.a(this));
        me0.a aVarC = me0.a.c(getLayoutInflater());
        kotlin.jvm.internal.s.h(aVarC, "inflate(...)");
        this.binding = aVarC;
        if (aVarC == null) {
            kotlin.jvm.internal.s.y("binding");
            aVarC = null;
        }
        setContentView(aVarC.getRoot());
        f70.k.d(C1418y.a(this), null, null, new h(null), 3, null);
        me0.a aVar2 = this.binding;
        if (aVar2 == null) {
            kotlin.jvm.internal.s.y("binding");
        } else {
            aVar = aVar2;
        }
        ComposeView composeView = aVar.f49731b;
        kotlin.jvm.internal.s.h(composeView, "composeView");
        C1424e.e(composeView, h4.m.c(885473038, true, new z30.p() { // from class: pc0.b0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return MainTabActivity.N0(this.f61220a, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.u, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        KVApp.INSTANCE.get().unRegisterListener(this.events);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        kotlin.jvm.internal.s.i(intent, "intent");
        super.onNewIntent(intent);
        G("MainTabActivity", "super.onNewIntent(intent)");
        s0().Z(intent);
        setIntent(new Intent());
    }

    @Override // pa0.a, androidx.fragment.app.u, android.app.Activity
    protected void onResume() {
        Trace traceG = hw.e.g("MainTabActivity.onResume");
        super.onResume();
        if (!KVApp.INSTANCE.get().K().a(this.shouldShowWR, this.isBackgroundedWithWaitingRoom, new z30.a() { // from class: pc0.q
            @Override // z30.a
            public final Object invoke() {
                return MainTabActivity.a1(this.f61272a);
            }
        })) {
            E();
        }
        traceG.stop();
    }

    @Override // pa0.a, androidx.appcompat.app.c, androidx.fragment.app.u, android.app.Activity
    protected void onStop() {
        me0.a aVar = this.binding;
        if (aVar == null) {
            kotlin.jvm.internal.s.y("binding");
            aVar = null;
        }
        ComposeView composeView = aVar.f49731b;
        kotlin.jvm.internal.s.h(composeView, "composeView");
        this.isBackgroundedWithWaitingRoom = composeView.getVisibility() == 0;
        this.shouldShowWR = true;
        super.onStop();
    }

    public final void q1() {
        C1851m0 c1851m0V0 = v0();
        if (c1851m0V0 != null) {
            C1434o.c(c1851m0V0, nl.kruidvat.voordeelkaart.R.id.myCardFragment, null, null, false, 14, null);
        }
    }

    public final void r1(Uri uri, String cookieUrl) {
        kotlin.jvm.internal.s.i(uri, "uri");
        String string = uri.toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        s1(string, cookieUrl);
    }

    public final void s1(String url, String cookieUrl) {
        kotlin.jvm.internal.s.i(url, "url");
        C1851m0 c1851m0V0 = v0();
        if (c1851m0V0 != null) {
            C1434o.d(c1851m0V0, b80.a.INSTANCE.c(url, cookieUrl), null, 2, null);
        }
    }

    public final void t1(Product product) {
        v1(this, product != null ? product.getCode() : null, false, false, 6, null);
    }

    public final void u1(String productCode, boolean scrollToMedicalInfo, boolean scrollToGSESInfo) {
        Bundle bundle = new Bundle();
        bundle.putString("productCode", productCode);
        if (scrollToMedicalInfo) {
            bundle.putBoolean("scrollToMedical", true);
        } else if (scrollToGSESInfo) {
            bundle.putBoolean("scrollToGSES", true);
        }
        C1886v1.a aVarD = new C1886v1.a().d(true);
        C1851m0 c1851m0V0 = v0();
        if (c1851m0V0 != null) {
            C1434o.c(c1851m0V0, nl.kruidvat.voordeelkaart.R.id.productDetailFragment, bundle, aVarD, false, 8, null);
        }
    }

    public final void w1(ProductListParams params) {
        kotlin.jvm.internal.s.i(params, "params");
        if (params.getPlpType().isPurchasedProduct()) {
            String strJ = KVApp.INSTANCE.get().J(aa0.a.GandalfAccountUrl);
            if (strJ != null) {
                f70.k.d(C1418y.a(this), e1.b(), null, new k(strJ, this, null), 2, null);
                return;
            }
            return;
        }
        C1851m0 c1851m0V0 = v0();
        if (c1851m0V0 != null) {
            C1434o.c(c1851m0V0, nl.kruidvat.voordeelkaart.R.id.productListFragment, ProductListFragment.f54637e.a(params), new C1886v1.a().d(true), false, 8, null);
        }
    }

    public final void x1(ra0.c customAction) {
        Bundle bundleB = customAction != null ? j7.c.b(z.a("custom_action", customAction.getValue())) : null;
        C1851m0 c1851m0V0 = v0();
        if (c1851m0V0 != null) {
            C1434o.c(c1851m0V0, nl.kruidvat.voordeelkaart.R.id.accountFragment, bundleB, null, false, 12, null);
        }
    }

    public final nl.kruidvat.customer.app.core.c y0() {
        return (nl.kruidvat.customer.app.core.c) this.urlManager.getValue();
    }

    public final void z1(String selectedTab) {
        C1851m0 c1851m0V0 = v0();
        if (c1851m0V0 != null) {
            c1851m0V0.P(b80.a.INSTANCE.b(true, selectedTab), x0().a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(boolean z11) {
    }
}
