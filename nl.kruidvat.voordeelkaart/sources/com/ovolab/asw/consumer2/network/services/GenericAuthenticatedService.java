package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationTab;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationTabIPXL;
import java.util.List;
import java.util.Map;
import jk0.a;
import jk0.f;
import jk0.j;
import jk0.n;
import jk0.o;
import jk0.p;
import jk0.y;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ve0.e0;

/* JADX INFO: compiled from: GenericAuthenticatedService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JN\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00042\u0016\b\u0001\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H§@¢\u0006\u0004\b\t\u0010\nJD\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0016\b\u0001\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H§@¢\u0006\u0004\b\t\u0010\fJN\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00042\u0016\b\u0001\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H§@¢\u0006\u0004\b\r\u0010\nJN\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00042\u0016\b\u0001\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H§@¢\u0006\u0004\b\u000e\u0010\nJD\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0016\b\u0001\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H§@¢\u0006\u0004\b\u000e\u0010\fJ8\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0016\b\u0001\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H§@¢\u0006\u0004\b\u000f\u0010\u0010J>\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00112\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0016\b\u0001\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H§@¢\u0006\u0004\b\u0012\u0010\u0010J&\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0015\u0010\u0016J&\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00130\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0018\u0010\u0016J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H§@¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/GenericAuthenticatedService;", "", "", "url", "", "body", "headers", "Lgk0/y;", "Lve0/e0;", "genericPost", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestBody", "(Ljava/lang/String;Ljava/lang/Object;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "genericPut", "genericPatch", "genericGet", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "get", "", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationTab;", "getNavigationCatalog", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationTabIPXL;", "getNavigationCatalogIPXL", "getGoogleServiceKeys", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface GenericAuthenticatedService {
    @f
    Object genericGet(@y String str, @j Map<String, String> map, Continuation<? super gk0.y<e0>> continuation);

    @n
    Object genericPatch(@y String str, @a Object obj, @j Map<String, String> map, Continuation<? super gk0.y<e0>> continuation);

    @n
    Object genericPatch(@y String str, @a Map<String, Object> map, @j Map<String, String> map2, Continuation<gk0.y<e0>> continuation);

    @o
    Object genericPost(@y String str, @a Object obj, @j Map<String, String> map, Continuation<? super gk0.y<e0>> continuation);

    @o
    Object genericPost(@y String str, @a Map<String, Object> map, @j Map<String, String> map2, Continuation<gk0.y<e0>> continuation);

    @p
    Object genericPut(@y String str, @a Map<String, Object> map, @j Map<String, String> map2, Continuation<gk0.y<e0>> continuation);

    @f
    <T> Object get(@y String str, @j Map<String, String> map, Continuation<? super gk0.y<T>> continuation);

    @f("googleservices/servicekey")
    Object getGoogleServiceKeys(Continuation<? super gk0.y<e0>> continuation);

    @f
    Object getNavigationCatalog(@y String str, Continuation<? super gk0.y<List<NavigationTab>>> continuation);

    @f
    Object getNavigationCatalogIPXL(@y String str, Continuation<? super gk0.y<List<NavigationTabIPXL>>> continuation);
}
