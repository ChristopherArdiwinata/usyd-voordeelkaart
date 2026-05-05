package p8;

import android.content.Context;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import androidx.datastore.preferences.PreferenceDataStoreFile;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import androidx.datastore.preferences.core.Preferences;
import com.adyen.threeds2.R;
import f70.o0;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.u;

/* JADX INFO: compiled from: GlanceStateDefinition.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010¨\u0006\u0012"}, d2 = {"Lp8/d;", "Lp8/c;", "Landroidx/datastore/preferences/core/Preferences;", "<init>", "()V", "Landroid/content/Context;", "context", "", "fileKey", "Ljava/io/File;", "b", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "Landroidx/datastore/core/DataStore;", "a", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lf70/o0;", "Lf70/o0;", "coroutineScope", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements c<Preferences> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static o0 coroutineScope;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f61123a = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f61125c = 8;

    /* JADX INFO: compiled from: GlanceStateDefinition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ljava/io/File;", "a", "()Ljava/io/File;"}, k = 3, mv = {1, 8, 0})
    static final class a extends u implements z30.a<File> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f61126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f61127c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, String str) {
            super(0);
            this.f61126b = context;
            this.f61127c = str;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            return PreferenceDataStoreFile.preferencesDataStoreFile(this.f61126b, this.f61127c);
        }
    }

    /* JADX INFO: compiled from: GlanceStateDefinition.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ljava/io/File;", "a", "()Ljava/io/File;"}, k = 3, mv = {1, 8, 0})
    static final class b extends u implements z30.a<File> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f61128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f61129c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, String str) {
            super(0);
            this.f61128b = context;
            this.f61129c = str;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            return PreferenceDataStoreFile.preferencesDataStoreFile(this.f61128b, this.f61129c);
        }
    }

    private d() {
    }

    @Override // p8.c
    public Object a(Context context, String str, Continuation<? super DataStore<Preferences>> continuation) {
        DataStore dataStoreCreate$default;
        o0 o0Var = coroutineScope;
        return (o0Var == null || (dataStoreCreate$default = PreferenceDataStoreFactory.create$default(PreferenceDataStoreFactory.INSTANCE, (ReplaceFileCorruptionHandler) null, (List) null, o0Var, new a(context, str), 3, (Object) null)) == null) ? PreferenceDataStoreFactory.create$default(PreferenceDataStoreFactory.INSTANCE, (ReplaceFileCorruptionHandler) null, (List) null, (o0) null, new b(context, str), 7, (Object) null) : dataStoreCreate$default;
    }

    @Override // p8.c
    public File b(Context context, String fileKey) {
        return PreferenceDataStoreFile.preferencesDataStoreFile(context, fileKey);
    }
}
