package bp;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.Serializable;
import ro.k;
import to.q;

/* JADX INFO: compiled from: PolymorphicTypeValidator.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements Serializable {

    /* JADX INFO: compiled from: PolymorphicTypeValidator.java */
    public static abstract class a extends c implements Serializable {
    }

    /* JADX INFO: compiled from: PolymorphicTypeValidator.java */
    public enum b {
        ALLOWED,
        DENIED,
        INDETERMINATE
    }

    public abstract b a(q<?> qVar, k kVar);

    public abstract b b(q<?> qVar, k kVar, String str) throws JsonMappingException;

    public abstract b c(q<?> qVar, k kVar, k kVar2) throws JsonMappingException;
}
