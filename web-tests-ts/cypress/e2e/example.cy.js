describe('loads', () => {
  it('has H1', () => {
    cy.visit('/');
    cy.get('h1').contains('Example Domain');
  });
});
