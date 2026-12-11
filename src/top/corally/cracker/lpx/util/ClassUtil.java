package top.corally.cracker.lpx.util;

import org.objectweb.asm.*;

import java.io.InputStream;
import java.lang.invoke.MethodHandles;
import java.util.Arrays;

/**
 * @author Corally
 */
public class ClassUtil {

    @SuppressWarnings("SameParameterValue")
    public static byte[] modifyClass(byte[] originalBytes,
                                     String methodName,
                                     String parmsType,
                                     String classPath,
                                     String fieldName,
                                     String fieldType,
                                     String targetOwner,
                                     String targetName,
                                     String targetDescriptor) {
        ClassReader cr = new ClassReader(originalBytes);
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_FRAMES);
        ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
            @Override
            public MethodVisitor visitMethod(
                    int access, String name, String desc, String signature, String[] exceptions
            ) {
                if (Arrays.equals(methodName.getBytes(), name.getBytes()) && Arrays.equals(parmsType.getBytes(), desc.getBytes())) {
                    return new MethodVisitor(Opcodes.ASM5, super.visitMethod(access, name, desc, signature, exceptions)) {
                        @Override
                        public void visitCode() {
                            mv.visitVarInsn(Opcodes.ALOAD, 0);
                            mv.visitFieldInsn(Opcodes.GETFIELD, classPath, fieldName, fieldType);
                            mv.visitMethodInsn(
                                    Opcodes.INVOKESTATIC,
                                    targetOwner,
                                    targetName,
                                    targetDescriptor,
                                    false
                            );
                            mv.visitInsn(Opcodes.ICONST_1);
                            mv.visitInsn(Opcodes.IRETURN);
                        }
                    };
                }
                return super.visitMethod(access, name, desc, signature, exceptions);
            }
        };
        cr.accept(cv, 0);
        return cw.toByteArray();
    }

    public static void defineClassInPackage(Class<?> packageAnchor, byte[] b) {
        try {
            MethodHandles.privateLookupIn(packageAnchor, MethodHandles.lookup()).defineClass(b);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to define class in package " + packageAnchor.getPackageName(), e);
        } catch (LinkageError e) {
            throw new RuntimeException("Class already defined in package " + packageAnchor.getPackageName()
                    + "; it must not be loaded before patching", e);
        }
    }

    public static byte[] getClassBytes(String path, Class<?> clazz) {
        ClassLoader loader = clazz.getClassLoader();
        try (InputStream is = loader == null ? null : loader.getResourceAsStream(path)) {
            if (is == null) {
                return null;
            }
            return StreamUtil.readAllBytesManual(is);
        } catch (Exception e) {
            throw new RuntimeException("Failed to read class bytes: " + path, e);
        }
    }
}
