    package org.example.Service;

    import org.aspectj.lang.ProceedingJoinPoint;
    import org.aspectj.lang.annotation.Around;
    import org.aspectj.lang.annotation.Aspect;
    import org.springframework.stereotype.Component;

    import java.util.Arrays;
    import java.util.Map;
    import java.util.Objects;
    import java.util.SplittableRandom;
    import java.util.concurrent.ConcurrentHashMap;

    @Aspect
    @Component
    public class CachingAspect {
        private final Map<String , String> cache =  new ConcurrentHashMap<>();

        @Around("@annotation(org.example.annotation.Cachable)")
        public Object cache(ProceedingJoinPoint pjp) throws Throwable
        {
            String key = pjp.getSignature().toShortString() +
                    Arrays.toString(pjp.getArgs());
            if(cache.containsKey(key))
            {
                System.out.println("Cache hit "+ key);
                return cache.get(key);
            }
            String result =  (String)pjp.proceed();
            cache.put(key,result);
            System.out.println("Order from Database");
            return result;
        }

    }
