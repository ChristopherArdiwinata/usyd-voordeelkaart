package nl.kruidvat.customer.service;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.core.app.m;
import ao.h;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.bumptech.glide.load.engine.GlideException;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.p0;
import com.neolane.android.v1.NeolaneException;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.user.User;
import f70.e1;
import f70.i;
import f70.k;
import f70.k0;
import f70.o0;
import java.io.IOException;
import java.util.Map;
import jn.a;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l30.z;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.core.KVUtils;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.service.KruidvatFirebaseMessagingService;
import qy.c;
import sr.e;
import sr.j;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: KruidvatFirebaseMessagingService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lnl/kruidvat/customer/service/KruidvatFirebaseMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "Lcom/google/firebase/messaging/p0;", "remoteMessage", "", "messageId", "deliveryId", OTUXParamsKeys.OT_UX_TITLE, "Ll30/j0;", "y", "(Lcom/google/firebase/messaging/p0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "bitmap", "w", "(Landroid/content/Context;Lcom/google/firebase/messaging/p0;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "token", "r", "(Ljava/lang/String;)V", "p", "(Lcom/google/firebase/messaging/p0;)V", "h", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class KruidvatFirebaseMessagingService extends FirebaseMessagingService {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f54767i = 8;

    /* JADX INFO: renamed from: nl.kruidvat.customer.service.KruidvatFirebaseMessagingService$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KruidvatFirebaseMessagingService.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0015\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000bR\u0014\u0010\u0017\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000bR\u0014\u0010\u0019\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000bR\u0014\u0010\u001a\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000bR\u0014\u0010\u001b\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u000bR\u0014\u0010\u001c\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lnl/kruidvat/customer/service/KruidvatFirebaseMessagingService$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ll30/j0;", "b", "(Landroid/content/Context;)V", "", "CHANNEL_ID", "Ljava/lang/String;", "DESCRIPTION", "", "NOTIFICATION_ID", "I", "CART_NOTIFICATION_ID", "TAG", "NOTIFICATION_MESSAGE_ID", "NOTIFICATION_DELIVERY_ID", "NOTIFICATION_TITLE", "NOTIFICATION_IMAGE_URL", "NOTIFICATION_PAGE_URL", "FROM_NOTIFICATION", "UTM_CAMPAIGN", "UTM_CONTENT", "UTM_MEDIUM", "UTM_SOURCE", "UTM_TERM", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: nl.kruidvat.customer.service.KruidvatFirebaseMessagingService$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KruidvatFirebaseMessagingService.kt */
        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"nl/kruidvat/customer/service/KruidvatFirebaseMessagingService$a$a", "Lqy/c$c;", "", "p0", "", "p1", "Ll30/j0;", "a", "(Ljava/lang/String;Ljava/lang/Object;)V", "Lcom/neolane/android/v1/NeolaneException;", "b", "(Lcom/neolane/android/v1/NeolaneException;Ljava/lang/Object;)V", "Ljava/io/IOException;", "c", "(Ljava/io/IOException;Ljava/lang/Object;)V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0860a implements c.InterfaceC0993c {
            C0860a() {
            }

            @Override // qy.c.InterfaceC0993c
            public void a(String p02, Object p12) {
                Log.d(Constants.PUSH, "FCMInstanceIDListenerService : onComplete " + p02 + " - " + p12);
            }

            @Override // qy.c.InterfaceC0993c
            public void b(NeolaneException p02, Object p12) {
                Log.d(Constants.PUSH, "FCMInstanceIDListenerService : onNeolaneException " + p02 + " - " + p12);
            }

            @Override // qy.c.InterfaceC0993c
            public void c(IOException p02, Object p12) {
                Log.d(Constants.PUSH, "FCMInstanceIDListenerService : onIOException " + p02 + " - " + p12);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(String str, Context context, j tokenTask) {
            s.i(tokenTask, "tokenTask");
            try {
                String str2 = (String) tokenTask.l();
                if (str2 != null) {
                    Log.d(Constants.PUSH, "adobeRegistration : token " + str2 + " \n card number " + str);
                    new qy.c(qy.b.c()).d(str2, str, r0.l(z.a("appVersionString", "6.7.0"), z.a("appVersionCode", 670039)), context, new C0860a());
                }
            } catch (Exception unused) {
            }
        }

        public final void b(final Context context) {
            LoyaltyInformation loyaltyInformation;
            s.i(context, "context");
            User user = KVApp.INSTANCE.getUser();
            final String cardNumber = (user == null || (loyaltyInformation = user.getLoyaltyInformation()) == null) ? null : loyaltyInformation.getCardNumber();
            if (cardNumber == null) {
                cardNumber = "";
            }
            try {
                s.f(FirebaseMessaging.n().q().d(new e() { // from class: qe0.a
                    @Override // sr.e
                    public final void a(j jVar) {
                        KruidvatFirebaseMessagingService.Companion.c(cardNumber, context, jVar);
                    }
                }));
            } catch (Exception unused) {
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: KruidvatFirebaseMessagingService.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"nl/kruidvat/customer/service/KruidvatFirebaseMessagingService$b", "Lqy/c$c;", "", "p0", "", "p1", "Ll30/j0;", "a", "(Ljava/lang/String;Ljava/lang/Object;)V", "Lcom/neolane/android/v1/NeolaneException;", "b", "(Lcom/neolane/android/v1/NeolaneException;Ljava/lang/Object;)V", "Ljava/io/IOException;", "c", "(Ljava/io/IOException;Ljava/lang/Object;)V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements c.InterfaceC0993c {
        b() {
        }

        @Override // qy.c.InterfaceC0993c
        public void a(String p02, Object p12) {
            Log.d("KVFBMessagingService", "notifyReceive -> onComplete");
        }

        @Override // qy.c.InterfaceC0993c
        public void b(NeolaneException p02, Object p12) {
            Log.d("KVFBMessagingService", "notifyReceive -> onNeolaneException");
        }

        @Override // qy.c.InterfaceC0993c
        public void c(IOException p02, Object p12) {
            Log.d("KVFBMessagingService", "notifyReceive -> onIOException");
        }
    }

    /* JADX INFO: compiled from: KruidvatFirebaseMessagingService.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"nl/kruidvat/customer/service/KruidvatFirebaseMessagingService$c", "Lao/h;", "Landroid/graphics/Bitmap;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "Lbo/h;", "target", "", "isFirstResource", "a", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lbo/h;Z)Z", "resource", "Ljn/a;", "dataSource", "b", "(Landroid/graphics/Bitmap;Ljava/lang/Object;Lbo/h;Ljn/a;Z)Z", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements h<Bitmap> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p0 f54769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f54770c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f54771d;

        c(p0 p0Var, String str, String str2) {
            this.f54769b = p0Var;
            this.f54770c = str;
            this.f54771d = str2;
        }

        @Override // ao.h
        public boolean a(GlideException e11, Object model, bo.h<Bitmap> target, boolean isFirstResource) {
            s.i(target, "target");
            KruidvatFirebaseMessagingService kruidvatFirebaseMessagingService = KruidvatFirebaseMessagingService.this;
            KruidvatFirebaseMessagingService.x(kruidvatFirebaseMessagingService, kruidvatFirebaseMessagingService, this.f54769b, this.f54770c, this.f54771d, null, 16, null);
            return true;
        }

        @Override // ao.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean j(Bitmap resource, Object model, bo.h<Bitmap> target, a dataSource, boolean isFirstResource) {
            s.i(resource, "resource");
            s.i(model, "model");
            s.i(dataSource, "dataSource");
            KruidvatFirebaseMessagingService kruidvatFirebaseMessagingService = KruidvatFirebaseMessagingService.this;
            kruidvatFirebaseMessagingService.w(kruidvatFirebaseMessagingService, this.f54769b, this.f54770c, this.f54771d, resource);
            return true;
        }
    }

    /* JADX INFO: compiled from: KruidvatFirebaseMessagingService.kt */
    @f(c = "nl.kruidvat.customer.service.KruidvatFirebaseMessagingService$onMessageReceived$1", f = "KruidvatFirebaseMessagingService.kt", l = {R.styleable.AppCompatTheme_dialogPreferredPadding}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f54772a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p0 f54774c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f54775d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f54776e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f54777f;

        /* JADX INFO: compiled from: KruidvatFirebaseMessagingService.kt */
        @f(c = "nl.kruidvat.customer.service.KruidvatFirebaseMessagingService$onMessageReceived$1$1", f = "KruidvatFirebaseMessagingService.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f54778a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ KruidvatFirebaseMessagingService f54779b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ p0 f54780c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f54781d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f54782e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f54783f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(KruidvatFirebaseMessagingService kruidvatFirebaseMessagingService, p0 p0Var, String str, String str2, String str3, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f54779b = kruidvatFirebaseMessagingService;
                this.f54780c = p0Var;
                this.f54781d = str;
                this.f54782e = str2;
                this.f54783f = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f54779b, this.f54780c, this.f54781d, this.f54782e, this.f54783f, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f54778a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                try {
                    KruidvatFirebaseMessagingService kruidvatFirebaseMessagingService = this.f54779b;
                    p0 p0Var = this.f54780c;
                    String str = this.f54781d;
                    String str2 = this.f54782e;
                    String str3 = this.f54783f;
                    if (str3 == null) {
                        str3 = "";
                    }
                    kruidvatFirebaseMessagingService.y(p0Var, str, str2, str3);
                } catch (Exception unused) {
                }
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(p0 p0Var, String str, String str2, String str3, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f54774c = p0Var;
            this.f54775d = str;
            this.f54776e = str2;
            this.f54777f = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return KruidvatFirebaseMessagingService.this.new d(this.f54774c, this.f54775d, this.f54776e, this.f54777f, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f54772a;
            if (i11 == 0) {
                v.b(obj);
                k0 k0VarB = e1.b();
                a aVar = new a(KruidvatFirebaseMessagingService.this, this.f54774c, this.f54775d, this.f54776e, this.f54777f, null);
                this.f54772a = 1;
                if (i.g(k0VarB, aVar, this) == objF) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(Context context, p0 remoteMessage, String messageId, String deliveryId, Bitmap bitmap) {
        String str;
        Map<String, String> mapF;
        m.e eVarH;
        Map<String, String> mapF2;
        Map<String, String> mapF3;
        Map<String, String> mapF4;
        String str2;
        String str3 = (remoteMessage == null || (mapF4 = remoteMessage.f()) == null || (str2 = mapF4.get("_msg")) == null) ? "" : str2;
        String str4 = null;
        String str5 = (remoteMessage == null || (mapF3 = remoteMessage.f()) == null) ? null : mapF3.get("Title");
        if (remoteMessage == null || (mapF2 = remoteMessage.f()) == null || (str = mapF2.get(Constants.DEEPLINK)) == null) {
            if (remoteMessage != null && (mapF = remoteMessage.f()) != null) {
                str4 = mapF.get("webpageURL");
            }
            str = str4;
        }
        Log.i(Constants.PUSH, "message: " + str3);
        Log.i(Constants.PUSH, "link: " + str);
        Intent intentB = MainTabActivity.Companion.b(MainTabActivity.INSTANCE, context, str, messageId == null ? "" : messageId, deliveryId, null, null, 48, null);
        intentB.setFlags(603979776);
        int i11 = Build.VERSION.SDK_INT;
        PendingIntent activity = PendingIntent.getActivity(context, 0, intentB, i11 >= 31 ? 167772160 : 134217728);
        Uri defaultUri = RingtoneManager.getDefaultUri(2);
        if (i11 >= 26) {
            String string = context.getString(nl.kruidvat.voordeelkaart.R.string.notification_channel_business);
            s.h(string, "getString(...)");
            oa0.a.a();
            NotificationChannel notificationChannelA = hq.d.a("Kruidvat_notification_channel", string, 3);
            notificationChannelA.setDescription("Kruidvat Notification Channel");
            Object systemService = KVApp.INSTANCE.get().getSystemService("notification");
            s.g(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).createNotificationChannel(notificationChannelA);
            eVarH = new m.e(context, notificationChannelA.getId()).t(2131165743).j(str5).i(str3).v(new m.c().h(str3)).e(true).u(defaultUri).h(activity);
        } else {
            eVarH = new m.e(context, "Kruidvat_notification_channel").t(2131165743).j(str5).i(str3).e(true).u(defaultUri).h(activity);
        }
        s.f(eVarH);
        if (bitmap != null) {
            eVarH.n(bitmap);
        }
        Object systemService2 = context.getSystemService("notification");
        s.g(systemService2, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService2).notify(111, eVarH.b());
    }

    static /* synthetic */ void x(KruidvatFirebaseMessagingService kruidvatFirebaseMessagingService, Context context, p0 p0Var, String str, String str2, Bitmap bitmap, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            bitmap = null;
        }
        kruidvatFirebaseMessagingService.w(context, p0Var, str, str2, bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(p0 remoteMessage, String messageId, String deliveryId, String title) {
        Map<String, String> mapF;
        qy.c cVar = new qy.c(qy.b.c());
        if (messageId != null && deliveryId != null) {
            cVar.b(Integer.valueOf(messageId), deliveryId, new b());
        }
        String str = (remoteMessage == null || (mapF = remoteMessage.f()) == null) ? null : mapF.get("imageURL");
        if (str != null) {
            com.bumptech.glide.b.t(this).h().M0(str).K0(new c(remoteMessage, messageId, deliveryId)).Q0();
        } else {
            w(this, remoteMessage, messageId, deliveryId, null);
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void p(p0 remoteMessage) {
        s.i(remoteMessage, "remoteMessage");
        super.p(remoteMessage);
        Map<String, String> mapF = remoteMessage.f();
        s.h(mapF, "getData(...)");
        k.d(f70.p0.a(e1.b()), null, null, new d(remoteMessage, mapF.get("_mId"), mapF.get("_dId"), mapF.get("Title"), null), 3, null);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void r(String token) {
        s.i(token, "token");
        super.r(token);
        try {
            if (r.q0(KVUtils.d(this, aa0.a.AdobeApiKey))) {
                return;
            }
            INSTANCE.b(this);
        } catch (Exception unused) {
        }
    }
}
