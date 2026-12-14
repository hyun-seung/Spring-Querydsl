package study.querydsl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class QuerydslApplicationTests {

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void jpaConnectsToH2() {
        Object result = entityManager.createNativeQuery("select 1").getSingleResult();

        assertThat(result).isEqualTo(1);
    }
}
