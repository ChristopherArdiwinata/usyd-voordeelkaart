package sq;

import android.os.IBinder;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;
import kq.q;
import sq.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class d<T> extends b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f69304a;

    private d(Object obj) {
        this.f69304a = obj;
    }

    @NonNull
    public static <T> T C(@NonNull b bVar) {
        if (bVar instanceof d) {
            return (T) ((d) bVar).f69304a;
        }
        IBinder iBinderAsBinder = bVar.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i11 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i11++;
                field = field2;
            }
        }
        if (i11 != 1) {
            int length = declaredFields.length;
            StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 53);
            sb2.append("Unexpected number of IObjectWrapper declared fields: ");
            sb2.append(length);
            throw new IllegalArgumentException(sb2.toString());
        }
        q.l(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return (T) field.get(iBinderAsBinder);
        } catch (IllegalAccessException e11) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e11);
        } catch (NullPointerException e12) {
            throw new IllegalArgumentException("Binder object is null.", e12);
        }
    }

    @NonNull
    public static <T> b t3(@NonNull T t11) {
        return new d(t11);
    }
}
