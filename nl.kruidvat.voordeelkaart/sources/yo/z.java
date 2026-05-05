package yo;

/* JADX INFO: compiled from: EnumNamingStrategyFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class z {
    public static ro.i a(Object obj, boolean z11) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof ro.i) {
            return (ro.i) obj;
        }
        if (!(obj instanceof Class)) {
            throw new IllegalArgumentException(String.format("AnnotationIntrospector returned EnumNamingStrategy definition of type %s; expected type `Class<EnumNamingStrategy>` instead", ip.h.h(obj)));
        }
        Class cls = (Class) obj;
        if (cls == ro.i.class) {
            return null;
        }
        if (ro.i.class.isAssignableFrom(cls)) {
            return (ro.i) ip.h.l(cls, z11);
        }
        throw new IllegalArgumentException(String.format("Problem with AnnotationIntrospector returned Class %s; expected `Class<EnumNamingStrategy>`", ip.h.h(cls)));
    }
}
