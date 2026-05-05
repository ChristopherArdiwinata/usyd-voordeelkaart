package ra0;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import nl.kruidvat.customer.app.core.KVApp;
import ra0.a;
import uc0.MyKvAdvantage;

/* JADX INFO: compiled from: AccountItemsBuilder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\n¢\u0006\u0004\b\u0015\u0010\u0013J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\n¢\u0006\u0004\b\u0017\u0010\u0013¨\u0006\u0018"}, d2 = {"Lra0/y0;", "", "<init>", "()V", "", "appVersionString", "", "showBabyClubItem", "userName", "userPoints", "", "Lra0/x0;", "d", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Ljava/util/List;", "c", "(Ljava/lang/String;ZLjava/lang/String;)Ljava/util/List;", "b", "(Ljava/lang/String;)Ljava/util/List;", "e", "()Ljava/util/List;", "Lra0/a1;", "f", "Luc0/i1;", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y0 f65322a = new y0();

    private y0() {
    }

    public final List<MyKvAdvantage> a() {
        return kotlin.collections.u.q(new MyKvAdvantage(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_first_advantage_title), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_first_advantage_hint), 2131165465), new MyKvAdvantage(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_second_advantage_title), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_second_advantage_hint), 2131165500), new MyKvAdvantage(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_third_advantage_title), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_third_advantage_hint), 2131165522), new MyKvAdvantage(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_fourth_advantage_title), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_fourth_advantage_hint), 2131165466), new MyKvAdvantage(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_fifth_advantage_title), Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.kruidvat_fifth_advantage_hint), 2131165545));
    }

    public final List<x0> b(String appVersionString) {
        kotlin.jvm.internal.s.i(appVersionString, "appVersionString");
        return kotlin.collections.u.q(new AccountLoginItem(a.l.f64969a), new AccountTitleItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_help)), new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.icon_helpdesk), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_customer_service), null, null, a.f.f64963a, 26, null), new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_store_account), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_stores), null, null, a.t.f64977a, 26, null), new AccountTitleItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_user_preferences)), new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_account_settings), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_privacy_settings), null, null, a.r.f64975a, 26, null), new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_terms_account), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_conditions), null, null, a.b.f64959a, 26, null), new AccountFooter(appVersionString));
    }

    public final List<x0> c(String appVersionString, boolean showBabyClubItem, String userName) {
        kotlin.jvm.internal.s.i(appVersionString, "appVersionString");
        List listC = kotlin.collections.u.c();
        listC.add(new AccountGreetingsItem(userName, null));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_account_cart), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_cart), null, null, a.o.f64972a, 26, null));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.icon_heart_empty), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_favorite_products), null, null, a.i.f64966a, 26, null));
        listC.add(new AccountTitleItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_kv_club)));
        Integer numValueOf = Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_tab_home);
        Integer numValueOf2 = Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_enroll);
        a.h hVar = a.h.f64965a;
        listC.add(new AccountNavItem(numValueOf, 0, numValueOf2, null, null, hVar, 26, null));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_tab_club), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_card), null, null, hVar, 26, null));
        if (showBabyClubItem) {
            listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_baby_club), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_babyclub), null, null, a.d.f64961a, 26, null));
        }
        listC.add(new AccountTitleItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_help)));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.icon_helpdesk), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_customer_service), null, null, a.f.f64963a, 26, null));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_store_account), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_stores), null, null, a.t.f64977a, 26, null));
        listC.add(new AccountTitleItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_user_preferences)));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.icon_person), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_personal_info), null, null, a.p.f64973a, 26, null));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_message_account), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_communicate_preferences), null, null, a.w.f64980a, 26, null));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_account_settings), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_privacy_settings), null, null, a.r.f64975a, 26, null));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_terms_account), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_conditions), null, null, a.b.f64959a, 26, null));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_logout), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_logout), null, null, a.m.f64970a, 26, null));
        listC.add(new AccountFooter(appVersionString));
        listC.add(c1.f65003g);
        return kotlin.collections.u.a(listC);
    }

    public final List<x0> d(String appVersionString, boolean showBabyClubItem, String userName, String userPoints) {
        kotlin.jvm.internal.s.i(appVersionString, "appVersionString");
        List listC = kotlin.collections.u.c();
        listC.add(new AccountGreetingsItem(userName, userPoints));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_account_cart), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_cart), null, null, a.o.f64972a, 26, null));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.icon_heart_empty), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_favorite_products), null, null, a.i.f64966a, 26, null));
        listC.add(new AccountTitleItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_kv_club)));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_tab_club), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_my_card), null, null, a.n.f64971a, 26, null));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_points_account), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_points), null, null, a.c.f64960a, 26, null));
        if (showBabyClubItem) {
            listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_baby_club), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_babyclub), null, null, a.d.f64961a, 26, null));
        }
        listC.add(new AccountTitleItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_help)));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.icon_helpdesk), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_customer_service), null, null, a.f.f64963a, 26, null));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_store_account), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_stores), null, null, a.t.f64977a, 26, null));
        listC.add(new AccountTitleItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_user_preferences)));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.icon_person), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_personal_info), null, null, a.p.f64973a, 26, null));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_message_account), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_communicate_preferences), null, null, a.w.f64980a, 26, null));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_account_settings), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_privacy_settings), null, null, a.r.f64975a, 26, null));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_terms_account), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_conditions), null, null, a.b.f64959a, 26, null));
        listC.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_logout), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_logout), null, null, a.m.f64970a, 26, null));
        listC.add(new AccountFooter(appVersionString));
        listC.add(c1.f65003g);
        return kotlin.collections.u.a(listC);
    }

    public final List<x0> e() {
        Integer numValueOf = Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_language);
        boolean zC = aa0.f.f1293a.c();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(kotlin.collections.u.q(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_notification), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_push_notifications), null, null, a.s.f64976a, 26, null), new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_location), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_location), null, null, a.k.f64968a, 26, null), new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_cookie), 0, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_cookie), null, null, a.e.f64962a, 26, null)));
        if (zC) {
            arrayList.add(new AccountTitleItem(numValueOf));
            arrayList.add(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_language), 0, numValueOf, null, KVApp.INSTANCE.get().M() ? "Nederlands" : "French", a.j.f64967a, 10, null));
        }
        return kotlin.collections.u.k1(arrayList);
    }

    public final List<AccountNavItem> f() {
        return kotlin.collections.u.q(new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_privacy), nl.kruidvat.voordeelkaart.R.drawable.ic_external_url, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.privacy_title), null, null, a.q.f64974a, 24, null), new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_terms_conditions), nl.kruidvat.voordeelkaart.R.drawable.ic_external_url, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_terms_conditions), null, null, a.u.f64978a, 24, null), new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_disclaimer), nl.kruidvat.voordeelkaart.R.drawable.ic_external_url, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_disclaimer), null, null, a.g.f64964a, 24, null), new AccountNavItem(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.icon_a11y_24), nl.kruidvat.voordeelkaart.R.drawable.ic_external_url, Integer.valueOf(nl.kruidvat.voordeelkaart.R.string.account_accessibility), null, null, a.C1020a.f64958a, 24, null));
    }
}
