package nl.kruidvat.customer.app.core;

import aa0.p2;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.ovolab.asw.consumer2.UserRepository;
import com.ovolab.asw.consumer2.UserState;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.aswgandalf.model.GandalfMapping;
import com.ovolab.aswgandalf.model.GandalfTemplate;
import da0.j;
import id0.ProductListParams;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C1426g;
import kotlin.C1433n;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import lk0.a;
import na0.i;
import na0.p;
import nl.kruidvat.customer.app.core.KVApp;
import nl.kruidvat.customer.app.core.d;
import nl.kruidvat.customer.app.model.deeplinks.DeepLinkScreen;
import nl.kruidvat.customer.app.model.deeplinks.DeepLinkTab;
import nl.kruidvat.customer.app.model.deeplinks.DeepLinkType;
import nl.kruidvat.customer.app.model.deeplinks.SupportedLink;
import nl.kruidvat.customer.app.model.deeplinks.UniversalLinkManagerConfiguration;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import nl.kruidvat.customer.model.PLPType;
import nl.kruidvat.customer.utils.f0;
import x60.k;
import x60.o;
import x60.r;
import z30.l;

/* JADX INFO: compiled from: KVUrlManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001@B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001cJ!\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010 J;\u0010#\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u001e\u001a\u00020\u00112\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b%\u0010&J7\u0010*\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010)\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\b*\u0010+J7\u0010,\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\b,\u0010-J?\u00103\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u000e00¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\f¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010.¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010.¢\u0006\u0004\b9\u00108J\u0017\u0010:\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010.¢\u0006\u0004\b:\u00108J\u001f\u0010<\u001a\u0004\u0018\u00010;2\u0006\u0010(\u001a\u00020'2\u0006\u0010/\u001a\u00020\f¢\u0006\u0004\b<\u0010=J!\u0010>\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010/\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lnl/kruidvat/customer/app/core/c;", "", "Lna0/i;", "categoriesRepository", "Lna0/p;", "gandalfMappingRepository", "<init>", "(Lna0/i;Lna0/p;)V", "Lnl/kruidvat/customer/app/ui/main/MainTabActivity;", "activity", "Landroid/net/Uri;", "uri", "", OTUXParamsKeys.OT_UX_TITLE, "Ll30/j0;", "A", "(Lnl/kruidvat/customer/app/ui/main/MainTabActivity;Landroid/net/Uri;Ljava/lang/String;)V", "", "n", "(Landroid/net/Uri;)Z", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "l", "(Landroid/net/Uri;)Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "Lid0/r0;", "q", "(Landroid/net/Uri;)Lid0/r0;", "Lnl/kruidvat/customer/app/core/d;", "m", "(Landroid/net/Uri;)Lnl/kruidvat/customer/app/core/d;", "o", "skipPlpCheck", "p", "(Landroid/net/Uri;Z)Lnl/kruidvat/customer/app/core/d;", "Lkotlin/Function0;", "onBeforeNavigation", "i", "(Lnl/kruidvat/customer/app/ui/main/MainTabActivity;Landroid/net/Uri;ZLz30/a;)Z", "s", "(Lnl/kruidvat/customer/app/ui/main/MainTabActivity;Landroid/net/Uri;)Z", "Landroid/content/Context;", "context", "inputUrl", "w", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)V", "v", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Z)V", "Landroid/app/Activity;", "url", "Lkotlin/Function1;", "Laa0/p2;", "onNavigate", "t", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lz30/l;)V", "k", "(Ljava/lang/String;)Z", "E", "(Landroid/app/Activity;)V", "C", m20.a.f49006c, "Landroid/content/ComponentName;", "r", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/ComponentName;", "F", "(Landroid/content/Context;Ljava/lang/String;)V", "a", "Lna0/i;", "b", "Lna0/p;", "c", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f52872d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final o f52873e = new o("[^/]+/b/?.+");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final o f52874f = new o("(?<=/b/)(.*?)(?=/|$)(?:.*)?$");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final o f52875g = new o("[^/]+/(c|lc)/?.+");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final o f52876h = new o("(?<=/(c|lc)/)(.*?)(?=/|$)(?:.*)?$");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final o f52877i = new o("/a/?.+");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final o f52878j = new o("(?<=/a/)(.*?)(?=/|$)");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final o f52879k = new o("^(?:/fr|/nl)?/search$");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final o f52880l = new o("^(?:/fr|/nl)?/search/(.+)$");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final o f52881m = new o(".*/(folders|folder|depliant)$");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f52882n = "https://%s.mini-games.tech/?code=%s&gift=%s";

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i categoriesRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p gandalfMappingRepository;

    /* JADX INFO: renamed from: nl.kruidvat.customer.app.core.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KVUrlManager.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001a\u0010\bJ\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001b\u0010\bJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001c\u0010\bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001d\u0010\bJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\bJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b!\u0010 J\u0017\u0010\"\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b$\u0010#J'\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010%2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b(\u0010\u0018J\u0017\u0010*\u001a\u00020\u00162\b\u0010)\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b*\u0010#J\u0017\u0010+\u001a\u00020\u00162\b\u0010)\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b+\u0010#J\u0017\u0010-\u001a\u0004\u0018\u00010\u00062\u0006\u0010,\u001a\u00020\u0006¢\u0006\u0004\b-\u0010\u0013R\u0014\u0010.\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00102\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00101R\u0014\u00103\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101R\u0014\u00104\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00101R\u0014\u00105\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00101R\u0014\u00106\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00101R\u0014\u00107\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00101R\u0014\u00108\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00101R\u0014\u00109\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00101R\u0014\u0010:\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b:\u0010/¨\u0006;"}, d2 = {"Lnl/kruidvat/customer/app/core/c$a;", "", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "t", "(Landroid/net/Uri;)Ljava/lang/String;", "Lx60/o;", "typeRegex", "codeRegex", "h", "(Landroid/net/Uri;Lx60/o;Lx60/o;)Ljava/lang/String;", "r", "s", "A", "url", "u", "(Ljava/lang/String;)Ljava/lang/String;", "imageUrl", "p", "", "z", "(Landroid/net/Uri;)Z", "y", "q", "i", "g", "j", "m", "e", "()Ljava/lang/String;", "f", "k", "(Ljava/lang/String;)Z", "l", "Ll30/s;", "n", "(Ljava/lang/String;)Ll30/s;", "v", "urlString", "w", "x", "pageName", "o", "TAG", "Ljava/lang/String;", "brandRegex", "Lx60/o;", "brandCodeRegex", "categoryRegex", "categoryCodeRegex", "promoRegex", "promoCodeRegex", "searchRegex", "newSearchPathRegex", "foldersRegex", "loyaltyGameCampaignReferralLink", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String A(Uri uri) {
            String string;
            String strD;
            if (uri != null && (string = uri.toString()) != null) {
                KVApp.Companion companion = KVApp.INSTANCE;
                String strD2 = companion.get().D(nl.kruidvat.customer.app.core.b.c(), aa0.a.FolderKvUrlPath);
                if (strD2 != null && r.Z(string, strD2, true) && (strD = companion.get().D(nl.kruidvat.customer.app.core.b.c(), aa0.a.FolderBaseUrl)) != null) {
                    return strD + "/" + uri.getQueryParameter("path");
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String h(Uri uri, o typeRegex, o codeRegex) {
            String path;
            k kVarD;
            if (uri == null || (path = uri.getPath()) == null || !typeRegex.b(path) || (kVarD = o.d(codeRegex, path, 0, 2, null)) == null) {
                return null;
            }
            return kVarD.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String r(Uri uri) {
            String queryParameter = uri.getQueryParameter("q");
            if (queryParameter == null || r.q0(queryParameter)) {
                return null;
            }
            return queryParameter;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String s(Uri uri) {
            String queryParameter = uri.getQueryParameter("sort");
            if (queryParameter == null || r.q0(queryParameter)) {
                return null;
            }
            return queryParameter;
        }

        private final String t(Uri uri) {
            if (uri == null) {
                return null;
            }
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() < 2) {
                return null;
            }
            s.f(pathSegments);
            return pathSegments.get(pathSegments.size() - 1);
        }

        public final String e() {
            String strD = KVApp.INSTANCE.get().D(nl.kruidvat.customer.app.core.b.c(), aa0.a.GandalfHomePageUrl);
            if (strD == null) {
                strD = "";
            }
            if (strD.length() == 0) {
                return null;
            }
            return strD;
        }

        public final String f() {
            String strD = KVApp.INSTANCE.get().D(nl.kruidvat.customer.app.core.b.c(), aa0.a.GandalfMultipleHomePages);
            if (strD == null) {
                strD = "";
            }
            if (strD.length() == 0) {
                return null;
            }
            return strD;
        }

        public final String g(Uri uri) {
            return h(uri, c.f52873e, c.f52874f);
        }

        public final String i(Uri uri) {
            if (z(uri)) {
                return t(uri);
            }
            if (y(uri)) {
                return q(uri);
            }
            return null;
        }

        public final String j(Uri uri) {
            return h(uri, c.f52877i, c.f52878j);
        }

        public final boolean k(String url) {
            List<String> list = (List) KVApp.INSTANCE.get().E(aa0.a.PurchasedProductsPaths);
            if (list == null || list.isEmpty()) {
                return false;
            }
            for (String str : list) {
                if (url != null && r.b0(url, str, false, 2, null)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean l(String url) {
            List<String> list = (List) KVApp.INSTANCE.get().E(aa0.a.PurchasedProductsInOfferPaths);
            if (list == null || list.isEmpty()) {
                return false;
            }
            for (String str : list) {
                if (url != null && r.b0(url, str, false, 2, null)) {
                    return true;
                }
            }
            return false;
        }

        public final String m(Uri uri) {
            String path;
            if (uri != null && (path = uri.getPath()) != null) {
                if (c.f52879k.b(path)) {
                    return uri.getQueryParameter("text");
                }
                if (c.f52880l.b(path)) {
                    return uri.getLastPathSegment();
                }
            }
            return null;
        }

        public final l30.s<Boolean, String> n(String url) {
            String strD = KVApp.INSTANCE.get().D(nl.kruidvat.customer.app.core.b.c(), aa0.a.PromoTaxonomyPath);
            if (strD == null) {
                return null;
            }
            if (url != null && !r.b0(url, strD, false, 2, null)) {
                return null;
            }
            Boolean bool = Boolean.TRUE;
            List<String> pathSegments = Uri.parse(url).getPathSegments();
            s.h(pathSegments, "getPathSegments(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : pathSegments) {
                if (!s.e((String) obj, strD)) {
                    arrayList.add(obj);
                }
            }
            return new l30.s<>(bool, u.G0(arrayList));
        }

        public final String o(String pageName) {
            String strJ;
            s.i(pageName, "pageName");
            if (r.q0(pageName) || (strJ = KVApp.INSTANCE.get().J(aa0.a.GenericGandalfPageUrl)) == null) {
                return null;
            }
            return r.P(strJ, "{pageId}", pageName, false, 4, null);
        }

        public final String p(String imageUrl) {
            if (imageUrl != null && r.V(imageUrl, "http", false, 2, null)) {
                return imageUrl;
            }
            if (imageUrl == null || !(!r.q0(imageUrl))) {
                return null;
            }
            String strP = (String) KVApp.INSTANCE.get().E(aa0.a.BaseUrlImages);
            if (!TextUtils.isEmpty(strP)) {
                strP = strP != null ? r.P(strP, "{lang}", nl.kruidvat.customer.app.core.b.c(), false, 4, null) : null;
            }
            return strP + imageUrl;
        }

        public final String q(Uri uri) {
            if (uri == null) {
                return null;
            }
            List<String> pathSegments = uri.getPathSegments();
            s.f(pathSegments);
            return (String) u.G0(pathSegments);
        }

        public final String u(String url) {
            if (url != null && r.V(url, "tel:", false, 2, null)) {
                return url;
            }
            String strP = url != null ? r.P(url, "{lang}", nl.kruidvat.customer.app.core.b.c(), false, 4, null) : null;
            if (strP == null || r.q0(strP)) {
                strP = null;
            } else if (!r.V(strP, "http", false, 2, null)) {
                String str = (String) KVApp.INSTANCE.get().E(aa0.a.WebViewBaseURL);
                if (!r.V(strP, "/", false, 2, null) && str != null && !r.G(str, "/", false, 2, null)) {
                    strP = "/" + strP;
                }
                strP = str + strP;
            }
            String str2 = (String) KVApp.INSTANCE.get().E(aa0.a.MobileView);
            if (str2 == null || strP == null || r.b0(strP, str2, false, 2, null)) {
                return strP;
            }
            return strP + (r.b0(strP, "?", false, 2, null) ? "&" : "?") + str2;
        }

        public final boolean v(Uri uri) {
            if (uri == null) {
                return false;
            }
            return w(uri.toString());
        }

        public final boolean w(String urlString) {
            String strD;
            if (urlString == null || (strD = KVApp.INSTANCE.get().D(nl.kruidvat.customer.app.core.b.c(), aa0.a.FolderBaseUrl)) == null) {
                return false;
            }
            return r.T(urlString, strD, true);
        }

        public final boolean x(String urlString) {
            if (urlString == null) {
                return false;
            }
            return c.f52881m.b(urlString);
        }

        public final boolean y(Uri uri) {
            if (uri == null) {
                return false;
            }
            return uri.getPathSegments().contains("lp");
        }

        public final boolean z(Uri uri) {
            if (uri == null) {
                return false;
            }
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() < 2) {
                return false;
            }
            s.f(pathSegments);
            return r.H(pathSegments.get(pathSegments.size() - 2), "p", true);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: KVUrlManager.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f52885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f52886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f52887c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f52888d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int[] f52889e;

        static {
            int[] iArr = new int[DeepLinkScreen.values().length];
            try {
                iArr[DeepLinkScreen.home.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeepLinkScreen.login.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeepLinkScreen.registration.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeepLinkScreen.profile.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DeepLinkScreen.loyalty_card.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DeepLinkScreen.user_preferences.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f52885a = iArr;
            int[] iArr2 = new int[DeepLinkTab.values().length];
            try {
                iArr2[DeepLinkTab.kvclub.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            f52886b = iArr2;
            int[] iArr3 = new int[DeepLinkType.values().length];
            try {
                iArr3[DeepLinkType.appScreen.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[DeepLinkType.appTab.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[DeepLinkType.gandalfScreen.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            f52887c = iArr3;
            int[] iArr4 = new int[GandalfTemplate.values().length];
            try {
                iArr4[GandalfTemplate.LANDING_PAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[GandalfTemplate.DEFAULT_PAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[GandalfTemplate.DIGITAL_SAVINGS_CAMPAIGN.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[GandalfTemplate.DIGITAL_SAVINGS_OVERVIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            f52888d = iArr4;
            int[] iArr5 = new int[p2.values().length];
            try {
                iArr5[p2.UNSPECIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            f52889e = iArr5;
        }
    }

    public c(i categoriesRepository, p gandalfMappingRepository) {
        s.i(categoriesRepository, "categoriesRepository");
        s.i(gandalfMappingRepository, "gandalfMappingRepository");
        this.categoriesRepository = categoriesRepository;
        this.gandalfMappingRepository = gandalfMappingRepository;
    }

    private final void A(MainTabActivity activity, Uri uri, String title) {
        List arrayList;
        String scheme = uri.getScheme();
        if (scheme != null && r.V(scheme, "http", false, 2, null)) {
            KVApp.Companion companion = KVApp.INSTANCE;
            String str = (String) companion.get().E(aa0.a.WebViewBaseURL);
            List list = (List) companion.get().E(aa0.a.WhiteListWebViewBaseURLs);
            if (list == null || (arrayList = u.n1(list)) == null) {
                arrayList = new ArrayList();
            }
            if (str != null) {
                arrayList.add(0, str);
            }
            List listP0 = u.p0(arrayList);
            if (!listP0.isEmpty()) {
                if (listP0 == null || !listP0.isEmpty()) {
                    Iterator it = listP0.iterator();
                    while (it.hasNext()) {
                        String host = Uri.parse((String) it.next()).getHost();
                        if (host == null || host.equals(uri.getHost())) {
                        }
                    }
                }
                F(activity, uri.toString());
                return;
            }
        }
        if (activity != null) {
            String string = uri.toString();
            s.h(string, "toString(...)");
            if (title == null) {
                title = INSTANCE.v(uri) ? activity.getString(nl.kruidvat.voordeelkaart.R.string.folder_webview_title) : null;
            }
            MainTabActivity.F1(activity, string, title, null, null, 12, null);
        }
    }

    static /* synthetic */ void B(c cVar, MainTabActivity mainTabActivity, Uri uri, String str, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str = null;
        }
        cVar.A(mainTabActivity, uri, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean j(c cVar, MainTabActivity mainTabActivity, Uri uri, boolean z11, z30.a aVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        if ((i11 & 8) != 0) {
            aVar = null;
        }
        return cVar.i(mainTabActivity, uri, z11, aVar);
    }

    private final boolean n(Uri uri) {
        String scheme = uri.getScheme();
        if (scheme != null && r.V(scheme, "http", false, 2, null)) {
            List listN = (List) KVApp.INSTANCE.get().E(aa0.a.EngagementEnabledUrls);
            if (listN == null) {
                listN = u.n();
            }
            Iterator it = listN.iterator();
            while (it.hasNext()) {
                String str = (String) ((LinkedTreeMap) it.next()).get("pattern");
                if (str != null) {
                    o oVar = new o(str);
                    String string = uri.toString();
                    s.h(string, "toString(...)");
                    if (oVar.b(string)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static /* synthetic */ void u(c cVar, Activity activity, String str, String str2, l lVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        cVar.t(activity, str, str2, lVar);
    }

    public static /* synthetic */ void x(c cVar, Context context, Uri uri, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str = null;
        }
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        cVar.v(context, uri, str, z11);
    }

    public static /* synthetic */ void y(c cVar, Context context, String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        cVar.w(context, str, str2, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(c cVar, MainTabActivity mainTabActivity, Uri uri, String str, boolean z11) {
        if (!z11) {
            s.f(uri);
            cVar.A(mainTabActivity, uri, str);
        }
        return j0.f45804a;
    }

    public final void C(Activity context) {
        String strD;
        if (context == null || (strD = KVApp.INSTANCE.get().D(nl.kruidvat.customer.app.core.b.c(), aa0.a.CustomerServiceWebAddress)) == null) {
            return;
        }
        MainTabActivity mainTabActivity = context instanceof MainTabActivity ? (MainTabActivity) context : null;
        if (mainTabActivity != null) {
            MainTabActivity.F1(mainTabActivity, strD, null, null, null, 14, null);
        }
    }

    public final void D(Activity context) {
        String str;
        if (context == null || (str = (String) KVApp.INSTANCE.get().E(aa0.a.CustomerServiceForgottenEmail)) == null) {
            return;
        }
        MainTabActivity mainTabActivity = context instanceof MainTabActivity ? (MainTabActivity) context : null;
        if (mainTabActivity != null) {
            MainTabActivity.F1(mainTabActivity, str, null, null, null, 14, null);
        }
    }

    public final void E(Activity context) {
        String str;
        if (context == null || (str = (String) KVApp.INSTANCE.get().E(aa0.a.GSESMoreInfoLink)) == null) {
            return;
        }
        MainTabActivity mainTabActivity = context instanceof MainTabActivity ? (MainTabActivity) context : null;
        if (mainTabActivity != null) {
            MainTabActivity.F1(mainTabActivity, str, null, null, null, 14, null);
        }
    }

    public final void F(Context context, String url) {
        if (context == null || url == null) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            ComponentName componentNameR = r(context, url);
            if (componentNameR != null) {
                intent.setComponent(componentNameR);
            }
            context.startActivity(intent);
        } catch (Exception unused) {
            Toast.makeText(context, context.getString(nl.kruidvat.voordeelkaart.R.string.error_message), 1).show();
        }
    }

    public final boolean i(MainTabActivity activity, Uri uri, boolean skipPlpCheck, z30.a<j0> onBeforeNavigation) {
        User user;
        s.i(uri, "uri");
        if (activity == null) {
            return false;
        }
        d dVarP = p(uri, skipPlpCheck);
        a.Companion companion = lk0.a.INSTANCE;
        companion.h("KVUrlManager").a("managed " + dVarP, new Object[0]);
        UserState value = UserRepository.INSTANCE.getUserState().getValue();
        UserState.Result result = value instanceof UserState.Result ? (UserState.Result) value : null;
        boolean zE = (result == null || (user = result.getUser()) == null) ? false : s.e(user.getLoyalty(), Boolean.TRUE);
        companion.a("[KVUrlManager] userState is loyalty user " + zE, new Object[0]);
        boolean z11 = dVarP != null;
        if (z11 && onBeforeNavigation != null) {
            onBeforeNavigation.invoke();
        }
        if (dVarP != null) {
            if (dVarP instanceof d.g) {
                activity.A1(j.f.f23723a);
                return z11;
            }
            if (dVarP instanceof d.f) {
                activity.l1(true);
                return z11;
            }
            if (dVarP instanceof d.C0820d) {
                MainTabActivity.i1(activity, null, 1, null);
                return z11;
            }
            if (dVarP instanceof d.n) {
                activity.B1();
                return z11;
            }
            if (!(dVarP instanceof d.a)) {
                if (dVarP instanceof d.l) {
                    MainTabActivity.y1(activity, null, 1, null);
                    return z11;
                }
                if (dVarP instanceof d.h) {
                    if (zE) {
                        activity.q1();
                        return z11;
                    }
                    activity.m1();
                    return z11;
                }
                if (dVarP instanceof d.o) {
                    activity.x1(ra0.c.USER_PREFERENCES);
                    return z11;
                }
                if (dVarP instanceof d.b) {
                    MainTabActivity.d1(activity, null, 1, null);
                    return z11;
                }
                if (dVarP instanceof d.ProductList) {
                    activity.w1(((d.ProductList) dVarP).getPlpParams());
                    return z11;
                }
                if (dVarP instanceof d.PromotionsList) {
                    activity.z1(((d.PromotionsList) dVarP).getTab());
                    return z11;
                }
                if (dVarP instanceof d.ProductDetails) {
                    String fragment = uri.getFragment();
                    activity.u1(((d.ProductDetails) dVarP).getProductCode(), false, fragment != null && r.H(fragment, "nature-impact-score", true));
                    return z11;
                }
                if (dVarP instanceof d.Gandalf) {
                    MainTabActivity.k1(activity, ((d.Gandalf) dVarP).getUrl(), null, 2, null);
                    return z11;
                }
                if (dVarP instanceof d.PDF) {
                    activity.r1(((d.PDF) dVarP).getUri(), uri.toString());
                    return z11;
                }
                if (!(dVarP instanceof d.DigitalSavings)) {
                    throw new NoWhenBranchMatchedException();
                }
                activity.e1(((d.DigitalSavings) dVarP).getUrl());
                return z11;
            }
            if (!s(activity, uri)) {
                activity.m1();
                return z11;
            }
        }
        return z11;
    }

    public final boolean k(String url) {
        s.i(url, "url");
        List list = (List) KVApp.INSTANCE.get().E(aa0.a.URLBlackList);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (r.b0(url, (String) it.next(), false, 2, null)) {
                    return true;
                }
            }
        }
        return (r.V(url, "https://", false, 2, null) || r.b0(url, "idea://", false, 2, null)) ? false : true;
    }

    public final NavigationCategoryHierarchy l(Uri uri) {
        String strH = INSTANCE.h(uri, f52875g, f52876h);
        if (strH != null) {
            return new NavigationCategoryHierarchy(null, null, null, null, null, strH, null, null, null, null, null, null, 4063, null);
        }
        NavigationCategoryHierarchy navigation = this.categoriesRepository.b().getValue().getNavigation();
        if (navigation != null) {
            return C1433n.a(navigation, uri);
        }
        return null;
    }

    public final d m(Uri uri) {
        List<SupportedLink> supportedLinks;
        Object next;
        s.i(uri, "uri");
        Map map = (Map) KVApp.INSTANCE.get().E(aa0.a.UniversalLinkManagerConfiguration);
        UniversalLinkManagerConfiguration universalLinkManagerConfiguration = map != null ? (UniversalLinkManagerConfiguration) new Gson().fromJson(new Gson().toJson(map), UniversalLinkManagerConfiguration.class) : null;
        if (universalLinkManagerConfiguration != null && (supportedLinks = universalLinkManagerConfiguration.getSupportedLinks()) != null) {
            Iterator<T> it = supportedLinks.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                SupportedLink supportedLink = (SupportedLink) next;
                String urlComponent = supportedLink.getUrlComponent();
                String path = s.e(urlComponent, "path") ? uri.getPath() : s.e(urlComponent, "host") ? uri.getHost() : uri.toString();
                if (path != null && new o(supportedLink.getPattern()).j(path)) {
                    break;
                }
            }
            SupportedLink supportedLink2 = (SupportedLink) next;
            if (supportedLink2 != null) {
                UserState value = UserRepository.INSTANCE.getUserState().getValue();
                UserState.Result result = value instanceof UserState.Result ? (UserState.Result) value : null;
                boolean z11 = (result != null ? result.getUser() : null) != null;
                lk0.a.INSTANCE.a("[KVUrlManager] userState is logged " + z11, new Object[0]);
                int i11 = b.f52887c[supportedLink2.getType().ordinal()];
                if (i11 == 1) {
                    DeepLinkScreen screenName = supportedLink2.getScreenName();
                    switch (screenName != null ? b.f52885a[screenName.ordinal()] : -1) {
                        case 1:
                            return d.f.f52895a;
                        case 2:
                        case 3:
                            return z11 ? d.f.f52895a : d.g.f52896a;
                        case 4:
                            return d.l.f52901a;
                        case 5:
                            return z11 ? d.h.f52897a : d.g.f52896a;
                        case 6:
                            return z11 ? d.o.f52904a : d.g.f52896a;
                        default:
                            return null;
                    }
                }
                if (i11 == 2) {
                    DeepLinkTab tabName = supportedLink2.getTabName();
                    if ((tabName != null ? b.f52886b[tabName.ordinal()] : -1) == 1) {
                        return d.a.f52890a;
                    }
                    return null;
                }
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                d dVarO = o(uri);
                if (dVarO != null) {
                    return dVarO;
                }
            }
        }
        return null;
    }

    public final d o(Uri uri) {
        String path;
        GandalfMapping gandalfMappingC;
        GandalfTemplate next;
        s.i(uri, "uri");
        String host = uri.getHost();
        if (host != null && !r.q0(host) && !s.e(host, KVApp.INSTANCE.get().getString(nl.kruidvat.voordeelkaart.R.string.mainDomain))) {
            uri = null;
        }
        if (uri != null && (path = uri.getPath()) != null && (gandalfMappingC = this.gandalfMappingRepository.c(path)) != null) {
            String pageName = gandalfMappingC.getPageName();
            String strO = pageName != null ? INSTANCE.o(pageName) : null;
            Iterator<GandalfTemplate> it = GandalfTemplate.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(next.getCode(), gandalfMappingC.getTemplate())) {
                    break;
                }
            }
            if (strO != null && next != null) {
                int i11 = b.f52888d[next.ordinal()];
                if (i11 == 1 || i11 == 2) {
                    return new d.Gandalf(strO);
                }
                if (i11 == 3 || i11 == 4) {
                    return new d.DigitalSavings(strO);
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return null;
    }

    public final d p(Uri uri, boolean skipPlpCheck) {
        String lastPathSegment;
        ProductListParams productListParamsQ;
        s.i(uri, "uri");
        String string = uri.toString();
        s.h(string, "toString(...)");
        d dVarM = m(uri);
        if (dVarM != null) {
            return dVarM;
        }
        if (!skipPlpCheck && (productListParamsQ = q(uri)) != null) {
            return new d.ProductList(productListParamsQ);
        }
        Companion companion = INSTANCE;
        l30.s<Boolean, String> sVarN = companion.n(string);
        if (sVarN != null && sVarN.c().booleanValue()) {
            return new d.PromotionsList(sVarN.d());
        }
        if (companion.l(string)) {
            return new d.ProductList(new ProductListParams(PLPType.PURCHASED_PRODUCTS_IN_OFFER, null, null, null, null, null, false, false, null, 510, null));
        }
        if (companion.k(string)) {
            return new d.ProductList(new ProductListParams(PLPType.PURCHASED_PRODUCTS, null, null, null, null, null, false, false, null, 510, null));
        }
        String strI = companion.i(uri);
        if (strI != null) {
            return new d.ProductDetails(strI);
        }
        if (uri.getPathSegments().contains("gandalf") && (lastPathSegment = uri.getLastPathSegment()) != null && r.F(lastPathSegment, ".json", true)) {
            return new d.Gandalf(string);
        }
        d dVarO = o(uri);
        if (dVarO != null) {
            return dVarO;
        }
        String lastPathSegment2 = uri.getLastPathSegment();
        if (lastPathSegment2 != null && r.G(lastPathSegment2, ".pdf", false, 2, null)) {
            return new d.PDF(uri);
        }
        KVApp.Companion companion2 = KVApp.INSTANCE;
        String str = (String) companion2.get().E(aa0.a.AppHomeUrl);
        if (str != null && s.e(string, str)) {
            return d.n.f52903a;
        }
        String str2 = (String) companion2.get().E(aa0.a.CartUrl);
        if (str2 != null && s.e(string, str2)) {
            return d.b.f52891a;
        }
        if (companion.x(string)) {
            return d.C0820d.f52893a;
        }
        ArrayList arrayList = (ArrayList) companion2.get().E(aa0.a.MyKvClubPaths);
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (r.b0(string, (String) it.next(), false, 2, null)) {
                    return d.a.f52890a;
                }
            }
        }
        Map map = (Map) KVApp.INSTANCE.get().E(aa0.a.MyKvClubUrl);
        if (map != null) {
            Collection collectionValues = map.values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it2 = collectionValues.iterator();
                while (it2.hasNext()) {
                    if (r.Z(string, (String) it2.next(), true)) {
                        return d.a.f52890a;
                    }
                }
            }
        }
        return null;
    }

    public final ProductListParams q(Uri uri) {
        s.i(uri, "uri");
        Companion companion = INSTANCE;
        String strR = companion.r(uri);
        lk0.a.INSTANCE.h("KVUrlManager").a("query " + strR, new Object[0]);
        String strJ = companion.j(uri);
        if (strJ != null) {
            return new ProductListParams(PLPType.PROMOTION, null, null, strJ, null, strR, false, false, null, 470, null);
        }
        NavigationCategoryHierarchy navigationCategoryHierarchyL = l(uri);
        if (navigationCategoryHierarchyL != null) {
            return new ProductListParams(PLPType.CATEGORY, navigationCategoryHierarchyL, null, null, null, strR, false, false, null, 476, null);
        }
        String strG = companion.g(uri);
        if (strG != null) {
            return new ProductListParams(PLPType.BRAND, null, strG, null, null, strR, false, false, null, 474, null);
        }
        String strM = companion.m(uri);
        if (strM != null) {
            return new ProductListParams(PLPType.SEARCH, null, null, null, yi0.a.c(strM).w1(), strR, false, false, companion.s(uri), OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF, null);
        }
        if (strR == null || uri.getPathSegments().contains("service")) {
            return null;
        }
        return new ProductListParams(PLPType.SEARCH, null, null, null, null, strR, false, false, null, 350, null);
    }

    public final ComponentName r(Context context, String url) {
        s.i(context, "context");
        s.i(url, "url");
        Uri uri = Uri.parse(url);
        Intent intent = new Intent("android.intent.action.VIEW");
        PackageManager packageManager = context.getPackageManager();
        intent.setDataAndType(uri, "text/html");
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        s.h(listQueryIntentActivities, "queryIntentActivities(...)");
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        if (!it.hasNext()) {
            return null;
        }
        ActivityInfo activityInfo = it.next().activityInfo;
        return new ComponentName(activityInfo.packageName, activityInfo.name);
    }

    public final boolean s(MainTabActivity activity, Uri uri) {
        s.i(uri, "uri");
        String queryParameter = uri.getQueryParameter("campaignId");
        if (queryParameter == null) {
            return false;
        }
        String queryParameter2 = uri.getQueryParameter("code");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        String queryParameter3 = uri.getQueryParameter("gift");
        String str = String.format(f52882n, Arrays.copyOf(new Object[]{queryParameter, queryParameter2, queryParameter3 != null ? queryParameter3 : ""}, 3));
        s.h(str, "format(...)");
        if (!n(Uri.parse(str))) {
            return false;
        }
        if (activity == null) {
            return true;
        }
        activity.f1(str, Integer.valueOf(nl.kruidvat.voordeelkaart.R.id.homeFragment));
        return true;
    }

    public final void t(Activity context, String url, String title, l<? super p2, j0> onNavigate) {
        s.i(url, "url");
        s.i(onNavigate, "onNavigate");
        if (context == null) {
            return;
        }
        Uri uri = Uri.parse(url);
        String scheme = uri.getScheme();
        if (scheme != null && r.V(scheme, "http", false, 2, null)) {
            x(this, context, uri, title, false, 8, null);
            return;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment != null) {
            p2 p2VarA = f0.a(lastPathSegment, context);
            if (b.f52889e[p2VarA.ordinal()] == 1) {
                x(this, context, uri, title, false, 8, null);
            } else {
                onNavigate.invoke(p2VarA);
            }
        }
    }

    public final void v(Context context, Uri uri, String title, boolean skipPlpCheck) {
        String string;
        if (uri == null || (string = uri.toString()) == null) {
            return;
        }
        w(context, string, title, skipPlpCheck);
    }

    public final void w(Context context, String inputUrl, final String title, boolean skipPlpCheck) {
        Companion companion;
        String strU;
        String strP;
        j0 j0Var = null;
        Activity activityB = context != null ? C1426g.b(context) : null;
        final MainTabActivity mainTabActivity = activityB instanceof MainTabActivity ? (MainTabActivity) activityB : null;
        if (mainTabActivity != null && (strU = (companion = INSTANCE).u(inputUrl)) != null) {
            if (r.q0(strU)) {
                strU = null;
            }
            if (strU != null) {
                final Uri uri = Uri.parse(strU);
                if (k(strU)) {
                    F(context, strU);
                    return;
                }
                s.f(uri);
                if (!j(this, mainTabActivity, uri, skipPlpCheck, null, 8, null)) {
                    String strA = companion.A(uri);
                    if (strA != null) {
                        B(this, mainTabActivity, Uri.parse(strA), null, 4, null);
                        return;
                    }
                    if (n(uri)) {
                        String string = uri.toString();
                        s.h(string, "toString(...)");
                        MainTabActivity.g1(mainTabActivity, string, null, 2, null);
                        return;
                    }
                    String lastPathSegment = uri.getLastPathSegment();
                    if (lastPathSegment != null) {
                        String strD = KVApp.INSTANCE.get().D(nl.kruidvat.customer.app.core.b.c(), aa0.a.GenericGandalfPageUrl);
                        if (strD != null && (strP = r.P(strD, "{pageId}", lastPathSegment, false, 4, null)) != null) {
                            mainTabActivity.j1(strP, new l() { // from class: aa0.n
                                @Override // z30.l
                                public final Object invoke(Object obj) {
                                    return nl.kruidvat.customer.app.core.c.z(this.f1302a, mainTabActivity, uri, title, ((Boolean) obj).booleanValue());
                                }
                            });
                            j0Var = j0.f45804a;
                        }
                        if (j0Var != null) {
                            return;
                        }
                    }
                    A(mainTabActivity, uri, title);
                }
            }
        }
    }
}
