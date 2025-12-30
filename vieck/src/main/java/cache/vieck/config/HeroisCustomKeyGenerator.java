package cache.vieck.config;

import org.jspecify.annotations.Nullable;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.Arrays;

    @Component("herosCustomKey")
    public class HeroisCustomKeyGenerator implements KeyGenerator {

        @Override
        public Object generate(Object target, Method method, Object... params) {
            return method.getName() + "::" + Arrays.toString(params);
        }

    }

