package basic.basic_crud.repository;

import basic.basic_crud.domain.Member;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class JpaMemberRepositoryTest {

//    @Autowired
//    JpaMemberRepository memberRepository;
    @Autowired
    MemberRepository memberRepository;

    @Autowired
    EntityManager em;

    @Test
    void save() {
    }

    @Test
    void findById() {
    }

    @Test
    void findByName() {
    }

    @DisplayName("모든 데이터 찾기")
    @Test
    void findAll() {
        // given
        List<Member> members_before = memberRepository.findAll();

        Member member1 = new Member();
        member1.setName("Thomas Jefferson");
        member1.setPhone("1234-0032");

        Member member2 = new Member();
        member2.setName("George Washington");
        member2.setPhone("111-2222");

        em.persist(member1);
        em.persist(member2);

        em.flush();
        em.clear();
        // when
        List<Member> members = memberRepository.findAll();
        int num_test = members.size() - members_before.size();

        // then
        Assertions.assertEquals(2, num_test);
    }
}