package t00;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lt00/a;", "", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "dataStore", "<init>", "(Landroidx/datastore/core/DataStore;)V", "", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "a", "criteo_release"}, k = 1, mv = {1, 9, 0})
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Preferences.Key f70303c = PreferencesKeys.stringKey("RETAILER_VISITOR_ID");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Preferences.Key f70304d = PreferencesKeys.longKey("RETAILER_VISITOR_ID_GENERATION_DATE");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataStore f70305a;

    public a(DataStore<Preferences> dataStore) {
        s.i(dataStore, "dataStore");
        this.f70305a = dataStore;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation<? super java.lang.String> r15) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t00.a.c(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
