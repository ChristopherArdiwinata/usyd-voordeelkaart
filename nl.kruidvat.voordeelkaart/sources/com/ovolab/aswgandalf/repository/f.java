package com.ovolab.aswgandalf.repository;

import android.content.Context;
import com.adyen.threeds2.R;
import com.google.gson.Gson;
import kotlin.Metadata;

/* JADX INFO: compiled from: CachePolicyRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\n\b\u0000\u0010\u0002 \u0000*\u00020\u00012\u00020\u0001J)\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ/\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/ovolab/aswgandalf/repository/f;", "", "Key", "Landroid/content/Context;", "context", "key", "Lcom/google/gson/Gson;", "gson", "Lcom/ovolab/aswgandalf/repository/a;", "a", "(Landroid/content/Context;Ljava/lang/Object;Lcom/google/gson/Gson;)Lcom/ovolab/aswgandalf/repository/a;", "value", "Ll30/j0;", "b", "(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/Object;Lcom/google/gson/Gson;)V", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface f<Key> {
    CacheEntry a(Context context, Key key, Gson gson);

    void b(Context context, Key key, Object value, Gson gson);
}
