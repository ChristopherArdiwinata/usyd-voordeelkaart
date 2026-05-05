package jq;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface i {
    <T extends h> T e(@NonNull String str, @NonNull Class<T> cls);

    Activity l();

    void o(@NonNull String str, @NonNull h hVar);

    void startActivityForResult(@NonNull Intent intent, int i11);
}
