package kotlin;

import android.net.Uri;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x60.o;
import x60.r;

/* JADX INFO: renamed from: ca0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavigationCategoryHierarchyExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "Landroid/net/Uri;", "uri", "a", "(Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;Landroid/net/Uri;)Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1433n {
    public static final NavigationCategoryHierarchy a(NavigationCategoryHierarchy navigationCategoryHierarchy, Uri uri) {
        List<NavigationCategoryHierarchy> subcategories;
        if (uri == null) {
            return null;
        }
        o oVar = new o("^(/[^/]*)?(" + (navigationCategoryHierarchy != null ? navigationCategoryHierarchy.getUrl() : null) + ")$");
        String path = uri.getPath();
        if (path != null && !r.q0(path)) {
            String path2 = uri.getPath();
            s.f(path2);
            if (oVar.b(path2)) {
                return navigationCategoryHierarchy;
            }
        }
        if (navigationCategoryHierarchy != null && (subcategories = navigationCategoryHierarchy.getSubcategories()) != null) {
            Iterator<T> it = subcategories.iterator();
            while (it.hasNext()) {
                NavigationCategoryHierarchy navigationCategoryHierarchyA = a((NavigationCategoryHierarchy) it.next(), uri);
                if (navigationCategoryHierarchyA != null) {
                    return navigationCategoryHierarchyA;
                }
            }
        }
        return null;
    }
}
