package ja;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: Initializer.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a<T> {
    @NonNull
    T create(@NonNull Context context);

    @NonNull
    List<Class<? extends a<?>>> dependencies();
}
