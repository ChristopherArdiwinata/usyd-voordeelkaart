package rb0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00000\bH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "root", "", "targetCategoryCode", "", "b", "(Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;Ljava/lang/String;)Ljava/util/List;", "current", "", "path", "", "a", "(Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;Ljava/lang/String;Ljava/util/List;)Z", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i1 {
    private static final boolean a(NavigationCategoryHierarchy navigationCategoryHierarchy, String str, List<NavigationCategoryHierarchy> list) {
        list.add(navigationCategoryHierarchy);
        if (kotlin.jvm.internal.s.e(navigationCategoryHierarchy.getCategoryCode(), str)) {
            return true;
        }
        List<NavigationCategoryHierarchy> subcategories = navigationCategoryHierarchy.getSubcategories();
        if (subcategories != null) {
            Iterator<T> it = subcategories.iterator();
            while (it.hasNext()) {
                if (a((NavigationCategoryHierarchy) it.next(), str, list)) {
                    return true;
                }
            }
        }
        List<NavigationCategoryHierarchy> subsections = navigationCategoryHierarchy.getSubsections();
        if (subsections != null) {
            Iterator<T> it2 = subsections.iterator();
            while (it2.hasNext()) {
                if (a((NavigationCategoryHierarchy) it2.next(), str, list)) {
                    return true;
                }
            }
        }
        list.remove(list.size() - 1);
        return false;
    }

    public static final List<NavigationCategoryHierarchy> b(NavigationCategoryHierarchy root, String targetCategoryCode) {
        kotlin.jvm.internal.s.i(root, "root");
        kotlin.jvm.internal.s.i(targetCategoryCode, "targetCategoryCode");
        ArrayList arrayList = new ArrayList();
        if (a(root, targetCategoryCode, arrayList)) {
            return arrayList;
        }
        return null;
    }
}
